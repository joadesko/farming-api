package app.adi.compas;

import com.fasterxml.jackson.databind.ObjectMapper;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfSystemProperty;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.RequestPostProcessor;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.Executors;

import static app.adi.compas.ParcelEndpointsVerificationTest.user;
import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest(properties = {
	"spring.datasource.url=${COMPAS_TEST_URL}",
	"spring.datasource.username=${COMPAS_TEST_USER:postgres}",
	"spring.datasource.password=${COMPAS_TEST_PASSWORD:}",
	"spring.jpa.show-sql=false",
	"logging.level.org.hibernate.orm.jdbc.bind=OFF"
})
@AutoConfigureMockMvc
@EnabledIfSystemProperty(named = "COMPAS_TEST_URL", matches = "jdbc:postgresql://.+")
class CampaignDecisionTest {
	@Autowired MockMvc mvc;
	@Autowired JdbcTemplate db;
	@Autowired ObjectMapper json;
	@Value("${adi.grant-response-secret}") String signingKey;
	private final RequestPostProcessor admin = user("admin", "DIRECTION_ADMIN", java.util.Set.of("CREATE_CAMPAIGN", "APPROVE_FERTILIZER_REQUEST"));
	private final String owner = UUID.randomUUID().toString();

	@Test
	@Transactional
	void campaignCanBeCreatedAllocatedEditedAndPublished() throws Exception {
		// Keep previously seeded campaigns outside this test's publication window.
		db.update("update campaign set published=false where name='Demo' and published=true and started_on > now() - interval '2 days'");
		String draft = """
				{"name":"Demo","startedOn":"2020-01-01T00:00:00.000Z","published":false}
				""";
		mvc.perform(post("/campaigns").with(admin).contentType("application/json").content("{}"))
				.andExpect(status().isNotAcceptable());
		String response = mvc.perform(post("/campaigns").with(admin).contentType("application/json").content(draft))
				.andExpect(status().isCreated()).andExpect(jsonPath("$.createdBy").value("admin"))
				.andReturn().getResponse().getContentAsString();
		int id = json.readTree(response).get("campaignId").asInt();
		String allocation = """
				{"campaignId":%d,"allocationData":[{"fertilizerType":{"id":1}}]}
				""".formatted(id);
		mvc.perform(post("/campaigns/government-allocation").with(admin).contentType("application/json")
				.content(allocation.replace("\"id\":1", "\"id\":-1"))).andExpect(status().isNotAcceptable());
		mvc.perform(post("/campaigns/government-allocation").with(admin).contentType("application/json").content(allocation))
				.andExpect(status().isCreated());
		mvc.perform(get("/campaigns/{id}/government-allocation",id).with(admin))
				.andExpect(jsonPath("$.allocationData[0].fertilizerType.name").isNotEmpty());
		mvc.perform(post("/campaigns").with(admin).contentType("application/json")
				.content(draft.replace("2020","2018").replace("\"published\"", "\"endedOn\":\"2019-01-01T00:00:00.000Z\",\"published\"")
						.replace("false","true"))).andExpect(status().isCreated());
		String published = draft.replace("false","true");
		for (String body : List.of(published, published.replace("Demo","Edited"))) {
			mvc.perform(put("/campaigns/{id}",id).with(admin).contentType("application/json").content(body))
					.andExpect(status().isOk()).andExpect(jsonPath("$.updatedBy").value("admin"));
		}
		mvc.perform(get("/campaigns/{id}",id).with(admin)).andExpect(status().isOk())
				.andExpect(jsonPath("$.name").value("Edited"));
		mvc.perform(get("/campaigns").with(admin)).andExpect(status().isOk());
		mvc.perform(get("/campaigns/opened").with(user(owner,"PRODUCER")))
				.andExpect(jsonPath("$[0].name").value("Edited"));
		mvc.perform(post("/campaigns").with(admin).contentType("application/json").content(published))
				.andExpect(status().isNotAcceptable()).andExpect(jsonPath("$.errorCode").value("CAMP00001"));
		mvc.perform(post("/campaigns").with(admin).contentType("application/json")
				.content(published.replace("\"published\"", "\"endedOn\":\"2020-01-01T00:00:00.000Z\",\"published\"")))
				.andExpect(status().isNotAcceptable()).andExpect(jsonPath("$.errorCode").value("CAMP00002"));
	}

	private String submit() throws Exception {
		int campaign = db.queryForObject("select nextval('campaign_id')", Integer.class);
		db.update("insert into campaign(campaign_id,name,started_on,published) values (?,'Demo',now()-interval '1 day',true)",campaign);
		db.update("insert into campaign_government_allocation values (?, '[{\"fertilizerType\":{\"id\":1}}]')",campaign);
		db.update("insert into producer(producer_id) values (?)",owner);
		db.update("insert into user_info(user_id,first_name,last_name,cni) values (?, 'Test','Producer',?)",owner,owner);
		String application = """
				{"campaignId":%d,"claimedFields":[{"cropType":1,"area":2}],
				 "claimedFertilizers":[{"fertilizerType":1,"requestedQuantity":3}]}
				""".formatted(campaign);
		mvc.perform(post("/grant-request").with(user(owner,"PRODUCER")).contentType("application/json").content(application))
				.andExpect(status().isCreated());
		return db.queryForObject("select id from grant_request where user_id=?",String.class,owner);
	}

	private String approval(String id) {
		return """
				{"grantRequestId":"%s","processedBy":"fake","approval":{"acceptedArea":2,"paymentMethods":[{"id":1}],
				"fertilizers":[{"fertilizer":{"id":1},"grantedQuantity":2}]}}
				""".formatted(id);
	}

	@Test
	void approvalReturnsSignedQuantitiesOnlyToTheProducer() throws Exception {
		String id = submit();
		int campaign = db.queryForObject("select campaign_id from grant_request where id=?", Integer.class,id);
		mvc.perform(put("/submissions").with(admin).contentType("application/json").content("{\"campaignId\":"+campaign+"}"))
				.andExpect(status().isOk()).andExpect(jsonPath("$.results[0].grantRequest.id").value(id));
		mvc.perform(get("/submissions/{id}",id).with(admin)).andExpect(status().isOk())
				.andExpect(jsonPath("$.producer.userId").value(owner)).andExpect(jsonPath("$.fertilizers").isNotEmpty());
		mvc.perform(post("/grant-response").with(admin).contentType("application/json")
				.content(approval(id).replace("Quantity\":2","Quantity\":4"))).andExpect(status().isNotAcceptable());
		mvc.perform(post("/grant-response").with(admin).contentType("application/json").content(approval(id)))
				.andExpect(status().isCreated());
		mvc.perform(get("/grant-response/{id}",id).with(admin)).andExpect(status().isOk())
				.andExpect(jsonPath("$.provided").value(false));
		String result = mvc.perform(get("/grant-response").with(user(owner,"PRODUCER")))
				.andExpect(status().isOk()).andExpect(jsonPath("$[0].processedBy").value("admin"))
				.andExpect(jsonPath("$[0].grantRequestId").value(id))
				.andExpect(jsonPath("$[0].approval.fertilizers[0].fertilizer.name").isNotEmpty())
				.andReturn().getResponse().getContentAsString();
		var decision = json.readTree(result).get(0);
		var claims = Jwts.parser().verifyWith(Keys.hmacShaKeyFor(Decoders.BASE64.decode(signingKey)))
				.build().parseSignedClaims(decision.get("hash").asText()).getPayload();
		assertEquals(decision.get("id").asText(),claims.get("r"));
		assertEquals(1,claims.get("g"));
		assertEquals(2,((Number)claims.get("1")).intValue());
		assertFalse(claims.containsKey("c"));
		mvc.perform(get("/grant-response").with(user("other","PRODUCER"))).andExpect(jsonPath("$.length()").value(0));
		mvc.perform(get("/grant-response/{id}",id).with(user("other","PRODUCER"))).andExpect(status().isForbidden());
	}

	@Test
	void rejectionNeedsReasonAndHasNoQrToken() throws Exception {
		String id = submit();
		String body = "{\"grantRequestId\":\"" + id + "\",\"reason\":\"Incomplete\"}";
		mvc.perform(post("/grant-response").with(admin).contentType("application/json").content(body.replace("Incomplete"," ")))
				.andExpect(status().isNotAcceptable());
		mvc.perform(post("/grant-response").with(admin).contentType("application/json").content(body))
				.andExpect(status().isCreated());
		mvc.perform(get("/grant-response").with(user(owner,"PRODUCER")))
				.andExpect(jsonPath("$[0].reason").value("Incomplete")).andExpect(jsonPath("$[0].hash").doesNotExist());
		mvc.perform(post("/grant-response").with(admin).contentType("application/json").content(approval(id)))
				.andExpect(status().isNotAcceptable()).andExpect(jsonPath("$.errorCode").value("REQ00001"));
	}

	@Test
	void simultaneousApprovalsCreateOneDecision() throws Exception {
		String body = approval(submit());
		try (var pool = Executors.newFixedThreadPool(2)) {
			var first = pool.submit(() -> decide("first",body));
			var second = pool.submit(() -> decide("second",body));
			assertEquals(List.of(201,406), List.of(first.get(),second.get()).stream().sorted().toList());
		}
	}

	private int decide(String name, String body) throws Exception {
		return mvc.perform(post("/grant-response").with(user(name,"DIRECTION_SUPER_ADMIN"))
				.contentType("application/json").content(body)).andReturn().getResponse().getStatus();
	}

	@Test
	void producersAndAgentsCannotManageCampaignsOrDecide() throws Exception {
		for (String role : List.of("PRODUCER","AGENT")) {
			var actor = user(owner,role);
			for (String path : List.of("/campaigns","/campaigns/government-allocation","/grant-response")) {
				mvc.perform(post(path).with(actor).contentType("application/json").content("{}")).andExpect(status().isForbidden());
			}
			mvc.perform(put("/campaigns/1").with(actor)).andExpect(status().isForbidden());
			mvc.perform(put("/submissions").with(actor)).andExpect(status().isForbidden());
		}
	}
}
