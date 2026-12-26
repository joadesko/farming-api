package app.adi.compas;

import app.adi.compas.dto.AuthorizationUserDTO;
import app.adi.compas.dto.ProfileDTO;
import app.adi.compas.dto.UserProfileDTO;
import app.adi.compas.entity.AccountEntity;
import app.adi.compas.entity.ProducerEntity;
import app.adi.compas.repository.ProducerRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfSystemProperty;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.RequestPostProcessor;

import java.sql.Timestamp;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

// Run with -DCOMPAS_TEST_URL pointing to a disposable PostgreSQL database.
@SpringBootTest(properties = {
	"spring.datasource.url=${COMPAS_TEST_URL}",
	"spring.datasource.username=${COMPAS_TEST_USER:postgres}",
	"spring.datasource.password=${COMPAS_TEST_PASSWORD:}",
	"spring.jpa.show-sql=false",
	"logging.level.org.hibernate.orm.jdbc.bind=OFF"
})
@AutoConfigureMockMvc
@EnabledIfSystemProperty(named = "COMPAS_TEST_URL", matches = "jdbc:postgresql://.+")
class ParcelEndpointsVerificationTest {
	private static final String URL = "/producers/me/parcels";
	@Autowired MockMvc mvc;
	@Autowired ProducerRepository producers;
	@Autowired JdbcTemplate db;
	@Autowired PasswordEncoder encoder;
	@Autowired ObjectMapper json;

	@Test
	void adminPermissionsAreCheckedOnEveryRequest() throws Exception {
		String id = UUID.randomUUID().toString();
		String password = UUID.randomUUID().toString();
		db.update("insert into user_info(user_id,first_name,last_name,cni) values (?,?,?,?)", id, "Admin", "Test", id);
		db.update("insert into user_profile(user_profile_id,user_id,profile_id) values (nextval('user_profile_id'),?,2)", id);
		db.update("""
				insert into account(account_id,user_id,username,password,account_expired,account_locked)
				values (nextval('account_id'),?,?,?,false,false)
				""", id, id, encoder.encode(password));
		String credentials = json.writeValueAsString(Map.of("username", id, "password", password));
		var result = mvc.perform(post("/login").contentType("application/json").content(credentials))
				.andExpect(status().isOk()).andReturn();
		String token = json.readTree(result.getResponse().getContentAsString()).get("accessToken").asText();
		mvc.perform(get("/dashboard").header("Authorization", "Bearer " + token)).andExpect(status().isForbidden());
		db.update("""
				insert into user_profile_security_function
				select user_profile_id, id from user_profile cross join security_function
				where user_id=? and role='VIEW_STATISTICS'
				""", id);
		mvc.perform(get("/dashboard").header("Authorization", "Bearer " + token)).andExpect(status().isOk());
		mvc.perform(get("/account/permissions").header("Authorization", "Bearer " + token))
				.andExpect(jsonPath("$[0]").value("VIEW_STATISTICS"));
		db.update("delete from user_profile_security_function where user_profile_id in (select user_profile_id from user_profile where user_id=?)", id);
		mvc.perform(get("/dashboard").header("Authorization", "Bearer " + token)).andExpect(status().isForbidden());
		db.update("update account set account_locked=true where user_id=?", id);
		mvc.perform(get("/dashboard").header("Authorization", "Bearer " + token)).andExpect(status().isUnauthorized());
	}

	@Test
	void producerCanCreateListAndRetryWithAccountIsolation() throws Exception {
		String first = UUID.randomUUID().toString();
		String second = UUID.randomUUID().toString();
		String parcel = UUID.randomUUID().toString();
		producers.save(new ProducerEntity(first));
		producers.save(new ProducerEntity(second));
		String body = """
				{"uuid":"%s","name":"Parcelle test","area":[
				  {"rank":1,"lat":14.697,"lon":-17.446},
				  {"rank":2,"lat":14.697,"lon":-17.4455},
				  {"rank":3,"lat":14.6965,"lon":-17.4455}
				]}
				""".formatted(parcel);

		mvc.perform(get(URL).with(user(first, "PRODUCER")))
				.andExpect(status().isOk()).andExpect(jsonPath("$.length()").value(0));
		mvc.perform(post(URL).with(user(first, "PRODUCER")).contentType("application/json").content(body))
				.andExpect(status().isCreated()).andExpect(jsonPath("$.uuid").value(parcel))
				.andExpect(jsonPath("$.createdAt").isNotEmpty()).andExpect(jsonPath("$.verified").value(false)).andExpect(jsonPath("$.area.length()").value(3));
		mvc.perform(post(URL).with(user(first, "PRODUCER")).contentType("application/json").content(body))
				.andExpect(status().isCreated()).andExpect(jsonPath("$.uuid").value(parcel));
		mvc.perform(get(URL).with(user(first, "PRODUCER")))
				.andExpect(status().isOk()).andExpect(jsonPath("$.length()").value(1));
		mvc.perform(get(URL).with(user(second, "PRODUCER")))
				.andExpect(status().isOk()).andExpect(jsonPath("$.length()").value(0));
		mvc.perform(post(URL).with(user(second, "PRODUCER")).contentType("application/json").content(body))
				.andExpect(status().isNotAcceptable()).andExpect(jsonPath("$.errorCode").value("PARCEL_ID_IN_USE"));
		mvc.perform(post(URL).with(user(first, "PRODUCER")).contentType("application/json")
						.content(body.replace("Parcelle test", "Parcelle changée")))
				.andExpect(status().isNotAcceptable()).andExpect(jsonPath("$.errorCode").value("PARCEL_ID_IN_USE"));
		mvc.perform(post(URL).with(user(first, "PRODUCER")).contentType("application/json")
						.content(body.replace("Parcelle test", "")))
				.andExpect(status().isNotAcceptable()).andExpect(jsonPath("$.errorCode").value("INVALID_PARCEL"));
		mvc.perform(get(URL).with(user(first, "AGENT"))).andExpect(status().isForbidden());
		mvc.perform(post(URL).with(user(first, "AGENT")).contentType("application/json").content(body))
				.andExpect(status().isForbidden());
	}

	@Test
	void registrationsKeepOtherFieldsAndDates() throws Exception {
		String owner = UUID.randomUUID().toString();
		String reg = UUID.randomUUID().toString();
		String other = UUID.randomUUID().toString();
		String id = UUID.randomUUID().toString();
		String extra = UUID.randomUUID().toString();
		producers.save(new ProducerEntity(owner));
		producers.save(new ProducerEntity(other));
		db.update("insert into user_info(user_id,first_name,last_name,cni) values (?,?,?,?)",owner,"A","B",owner);
		db.update("insert into registration(id,registered_user,type,agent_id,unfinished) values (?,?,0,'test',false)",reg,owner);
		db.update("insert into field(id,producer_id,name,area,verified) values (?,?,'Extra','[]',false)",extra,owner);
		String payload = """
			{"id":"%s","type":0,"data":{"firstName":"A","lastName":"B","cni":"%s","fields":[
			  {"uuid":"%s","name":"Agent parcel","verified":false,"area":[
			  {"rank":1,"lat":14.7,"lon":-17.44},{"rank":2,"lat":14.71,"lon":-17.45},
			  {"rank":3,"lat":14.72,"lon":-17.44}]}]}}
			""".formatted(reg,owner,id);
		mvc.perform(post("/registration").with(user("test","AGENT")).contentType("application/json").content(payload))
			.andExpect(status().isCreated()).andExpect(jsonPath("$.data.fields[0].createdAt").isNotEmpty())
			.andExpect(jsonPath("$.data.fields[0].verified").value(true));
		mvc.perform(post("/registration").with(user("other","AGENT")).contentType("application/json").content(payload))
			.andExpect(status().isNotFound());
		var stamp = db.queryForObject("select created_at from field where id=?",Timestamp.class,id);
		mvc.perform(post("/registration").with(user("test","AGENT")).contentType("application/json").content(payload.replace("Agent parcel","Updated")))
			.andExpect(status().isCreated());
		assertEquals(stamp,db.queryForObject("select created_at from field where id=?",Timestamp.class,id));
		assertEquals("Updated",db.queryForObject("select name from field where id=?",String.class,id));
		assertEquals("Extra",db.queryForObject("select name from field where id=?",String.class,extra));
		String foreign = UUID.randomUUID().toString();
		db.update("insert into field(id,producer_id,name,area,verified) values (?,?,'Foreign','[]',false)",foreign,other);
		mvc.perform(post("/registration").with(user("test","AGENT")).contentType("application/json").content(payload.replace(id,foreign)))
			.andExpect(status().isNotAcceptable()).andExpect(jsonPath("$.errorCode").value("PARCEL_ID_IN_USE"));
	}

	@Test
	void newRegistrationUsesTheAuthenticatedAgent() throws Exception {
		String id = UUID.randomUUID().toString();
		String field = UUID.randomUUID().toString();
		String payload = """
				{"id":"%s","agentId":"ignored","type":0,"data":{
				  "firstName":"Test","lastName":"Producer","cni":"%s","fields":[
					{"uuid":"%s","name":"Field","area":[
					  {"rank":1,"lat":14.7,"lon":-17.44},{"rank":2,"lat":14.71,"lon":-17.45},
					  {"rank":3,"lat":14.72,"lon":-17.44}]}]}}
				""".formatted(id, id, field);
		mvc.perform(post("/registration").with(user("agent","AGENT")).contentType("application/json").content(payload))
				.andExpect(status().isCreated()).andExpect(jsonPath("$.agentId").value("agent"))
				.andExpect(jsonPath("$.data.fields[0].verified").value(true));
		assertEquals("agent", db.queryForObject("select verified_by from field where id=?", String.class, field));
	}

	@Test
	void programSubmission() throws Exception {
		String a=UUID.randomUUID().toString(), b=UUID.randomUUID().toString();
		producers.save(new ProducerEntity(a));
		producers.save(new ProducerEntity(b));
		db.update("insert into crop(id,name) values (101010,'Test') on conflict do nothing");
		db.update("insert into campaign(campaign_id,name,started_on,published) values (101010,'Demo',now()-interval '1 day',true) on conflict do nothing");
		db.update("insert into campaign_government_allocation(campaign_id,allocation_data) values (101010,'[{\"fertilizerType\":{\"id\":27}}]') on conflict do nothing");
		mvc.perform(get("/campaigns/opened").with(user(a,"PRODUCER"))).andExpect(status().isOk())
			.andExpect(jsonPath("$[?(@.campaignId == 101010)].fertilizerTypeIds[0]").value(org.hamcrest.Matchers.contains(27)));
		String body = """
		   {"id":"override","userId":"fake","campaignId":101010,"fieldArea":999,
			"claimedFields":[{"cropType":101010,"area":2.5}],
			"claimedFertilizers":[{"fertilizerType":27,"requestedQuantity":3}]}
		   """;
		mvc.perform(post("/grant-request").with(user(a,"AGENT")).contentType("application/json").content(body)).andExpect(status().isForbidden());
		for (String bad : List.of(body.replace("101010","101011"),body.replace(":27",":28"),body.replace("2.5","-2"))) {
			mvc.perform(post("/grant-request").with(user(a,"PRODUCER")).contentType("application/json").content(bad)).andExpect(status().isNotAcceptable());
		}
		for (String producer : List.of(a,b)) {
			mvc.perform(post("/grant-request").with(user(producer,"PRODUCER")).contentType("application/json").content(body)).andExpect(status().isCreated());
			mvc.perform(get("/grant-request").with(user(producer,"PRODUCER"))).andExpect(status().isOk())
				.andExpect(jsonPath("$.length()").value(1)).andExpect(jsonPath("$[0].userId").value(producer))
				.andExpect(jsonPath("$[0].fieldArea").value(2.5)).andExpect(jsonPath("$[0].date").isNotEmpty());
			mvc.perform(post("/grant-request").with(user(producer,"PRODUCER")).contentType("application/json").content(body))
				.andExpect(status().isNotAcceptable()).andExpect(jsonPath("$.errorCode").value("REQ_ALREADY_SUBMITTED"));
		}
	}

	@Test
	void onlyDirectionAdminsCanEditProducerDetails() throws Exception {
		String id = UUID.randomUUID().toString();
		String field = UUID.randomUUID().toString();
		db.update("insert into user_info(user_id,first_name,last_name,cni,created_by) values (?,?,?,?,?)",
				id, "Test", "Test", id, "original-agent");
		producers.save(new ProducerEntity(id));
		db.update("insert into field(id,name,producer_id,verified,area) values (?,?,?,true,'[]')", field, "Test", id);
		String body = """
				{"firstName":" Awa ","lastName":"Fall","dateOfBirth":"1992-03-02","placeOfBirth":"Dakar",
				 "cni":"%s","contact":{"mainMobilePhone":"(+221) 77-000-00-00","email":"test@example.org"},
				 "address":{"region":"Dakar","regionCode":1},"userId":"ignored","updatedBy":"ignored",
				 "fields":[],"accountLocked":true}
				""".formatted(field);
		String url = "/producers/" + id;
		for (String role : List.of("AGENT", "PRODUCER", "SDDR_ADMIN", "SDDR_SUPER_ADMIN")) {
			mvc.perform(put(url).with(user("other", role)).contentType("application/json").content(body))
					.andExpect(status().isForbidden());
		}
		mvc.perform(put(url).with(user("admin", "DIRECTION_ADMIN")).contentType("application/json").content(body))
				.andExpect(status().isOk()).andExpect(jsonPath("$.updatedBy").value("admin"));
		var editor = user("editor", "DIRECTION_SUPER_ADMIN");
		mvc.perform(put(url).with(editor).contentType("application/json").content(body))
				.andExpect(status().isOk()).andExpect(jsonPath("$.updatedBy").value("editor"))
				.andExpect(jsonPath("$.lastModified").isNotEmpty());
		mvc.perform(get(url).with(user("reader", "DIRECTION_ADMIN")))
				.andExpect(status().isOk()).andExpect(jsonPath("$.userId").value(id))
				.andExpect(jsonPath("$.firstName").value("Awa")).andExpect(jsonPath("$.lastName").value("Fall"))
				.andExpect(jsonPath("$.cni").value(field)).andExpect(jsonPath("$.placeOfBirth").value("Dakar"))
				.andExpect(jsonPath("$.dateOfBirth").value("1992-03-02"))
				.andExpect(jsonPath("$.contact.email").value("test@example.org"))
				.andExpect(jsonPath("$.address.regionCode").value(1))
				.andExpect(jsonPath("$.createdBy").value("original-agent"))
				.andExpect(jsonPath("$.fields[0].uuid").value(field))
				.andExpect(jsonPath("$.fields[0].verified").value(true));
	}

	@Test
	void producerEditRejectsInvalidChangesAndProtectsLogin() throws Exception {
		String id = UUID.randomUUID().toString();
		String other = UUID.randomUUID().toString();
		for (String userId : List.of(id, other)) {
			db.update("insert into user_info(user_id,first_name,last_name,cni) values (?,?,?,?)", userId, "Test", "Test", userId);
		}
		producers.save(new ProducerEntity(id));
		db.update("""
				insert into account(account_id,user_id,username,password,account_expired,account_locked)
				values (nextval('account_id'),?,?,?,false,false)
				""", id, id, encoder.encode(id));
		var editor = user("editor", "DIRECTION_SUPER_ADMIN");
		String body = """
				{"firstName":"Awa","lastName":"Fall","cni":"%s","dateOfBirth":"1990-01-01","contact":{"mainMobilePhone":"%s"}}
				""";
		mvc.perform(put("/producers/" + other).with(editor).contentType("application/json").content(body.formatted(other, other)))
				.andExpect(status().isNotFound());
		for (String bad : List.of(body.formatted(other, id), body.formatted(id, other), body.formatted(" ", id),
				body.formatted(id, id).replace("1990", "2999"), body.formatted(id, id).replace("Awa", " "))) {
			mvc.perform(put("/producers/" + id).with(editor).contentType("application/json").content(bad))
					.andExpect(status().isNotAcceptable());
		}
		assertEquals("Test", db.queryForObject("select first_name from user_info where user_id=?", String.class, id));
		mvc.perform(put("/producers/" + id).with(editor).contentType("application/json").content(body.formatted(id, id)))
				.andExpect(status().isOk());
		assertEquals(id, db.queryForObject("select username from account where user_id=?", String.class, id));
	}

	@Test
	void adminEditsPreserveOwnerAndOnlyBoundaryChangesResetVerification() throws Exception {
		String id = UUID.randomUUID().toString(), owner = UUID.randomUUID().toString();
		producers.save(new ProducerEntity(owner));
		String area = """
				[{"rank":1,"lat":14,"lon":-17},{"rank":2,"lat":14,"lon":-16},
				 {"rank":3,"lat":15,"lon":-16},{"rank":4,"lat":15,"lon":-17}]
				""";
		db.update("""
				insert into field(id,producer_id,name,area,verified,verified_at,verified_by)
				values(?,?, 'Nord',cast(? as jsonb),true,now(),'agent')
				""", id, owner, area);
		String url = "/parcels/" + id;
		String rename = """
				{"name":"Sud","producerId":"other","verified":false,"updatedBy":"other"}
				""";
		for (String role : List.of("PRODUCER","AGENT","SDDR_ADMIN","SDDR_SUPER_ADMIN")) {
			mvc.perform(put(url).with(user("other",role)).contentType("application/json").content(rename))
					.andExpect(status().isForbidden());
		}
		var admin = user("admin","DIRECTION_ADMIN");
		var superAdmin = user("super","DIRECTION_SUPER_ADMIN");
		mvc.perform(put("/parcels/unknown").with(admin).contentType("application/json").content(rename))
				.andExpect(status().isNotFound());
		mvc.perform(put(url).with(admin).contentType("application/json").content(rename))
				.andExpect(status().isOk()).andExpect(jsonPath("$.name").value("Sud"))
				.andExpect(jsonPath("$.producerId").value(owner)).andExpect(jsonPath("$.verified").value(true))
				.andExpect(jsonPath("$.verifiedAt").isNotEmpty()).andExpect(jsonPath("$.updatedAt").isNotEmpty());
		assertEquals("admin", db.queryForObject("select updated_by from field where id=?", String.class, id));
		assertEquals("agent", db.queryForObject("select verified_by from field where id=?", String.class, id));
		String update = """
				{"name":"Sud","verified":true,"area":%s}
				""";
		mvc.perform(put(url).with(admin).contentType("application/json").content(update.formatted(area)))
				.andExpect(status().isOk()).andExpect(jsonPath("$.verified").value(true));
		for (String bad : List.of("[]", area.replace("14","120"), area.replace("3,","1,"),
				area.replace("2,","9,"), area.replace("15","14"), area.replace("\"lat\":14,",""))) {
			mvc.perform(put(url).with(admin).contentType("application/json").content(update.formatted(bad)))
					.andExpect(status().isNotAcceptable());
		}
		mvc.perform(put(url).with(superAdmin).contentType("application/json").content(update.formatted(area.replace("15","16"))))
				.andExpect(status().isOk()).andExpect(jsonPath("$.verified").value(false));
		assertEquals("super", db.queryForObject("""
				select updated_by from field where id=? and verified_at is null and verified_by is null
				""", String.class, id));
		mvc.perform(get(URL).with(user(owner, "PRODUCER"))).andExpect(jsonPath("$[0].verified").value(false))
				.andExpect(jsonPath("$[0].area[?(@.rank == 3)].lat").value(org.hamcrest.Matchers.contains(16.0)));
		mvc.perform(put(url + "/verify").with(user("agent","AGENT"))).andExpect(status().isOk())
				.andExpect(jsonPath("$.verified").value(true));
	}

	@Test
	void swaggerVisibility() throws Exception {
		mvc.perform(get("/adi-authorization-service")).andExpect(status().isOk())
			.andExpect(jsonPath("$.paths['/parcels/{id}'].put").exists())
			.andExpect(jsonPath("$.paths['/producers/{producerId}'].put").exists())
			.andExpect(jsonPath("$.paths['/campaigns/opened'].get").exists())
			.andExpect(jsonPath("$.paths['/grant-request'].post").exists())
			.andExpect(jsonPath("$.paths['/grant-request'].get").exists())
			.andExpect(jsonPath("$.paths['/grant-response'].post").exists())
			.andExpect(jsonPath("$.paths['/grant-response'].get").exists())
			.andExpect(jsonPath("$.paths['/campaigns'].post").exists())
			.andExpect(jsonPath("$.paths['/campaigns/{campaignId}'].put").exists())
			.andExpect(jsonPath("$.paths['/campaigns/government-allocation'].post").exists())
			.andExpect(jsonPath("$.paths['/submissions'].put").exists());
	}

	@Test
	void adminsCanInspectAndAgentsCanVerifyOnce() throws Exception {
		String owner = UUID.randomUUID().toString();
		String id = UUID.randomUUID().toString();
		producers.save(new ProducerEntity(owner));
		db.update("insert into user_info(user_id,first_name,last_name,cni) values (?,?,?,?)", owner,"A","B",owner);
		db.update("insert into field(id,producer_id,name,area,verified) values (?,?,'Test','[]',false)", id,owner);
		var admin = user("admin", "DIRECTION_ADMIN");
		var agent = user("agent", "AGENT");
		var producer = user(owner, "PRODUCER");
		int pending = db.queryForObject("select count(*) from field where not verified", Integer.class);
		mvc.perform(get("/dashboard").with(admin)).andExpect(status().isOk())
				.andExpect(jsonPath("$.pendingParcels").value(pending));
		mvc.perform(get("/producers/{id}", owner).with(admin)).andExpect(status().isOk())
				.andExpect(jsonPath("$.fields[0].uuid").value(id))
				.andExpect(jsonPath("$.fields[0].verified").value(false));
		mvc.perform(get("/producers/{id}", "unknown").with(admin)).andExpect(status().isNotFound());
		mvc.perform(get("/parcels/pending").with(agent)).andExpect(status().isOk())
				.andExpect(jsonPath("$.totalElements").value(pending));
		mvc.perform(put("/parcels/{id}/verify", id).with(producer)).andExpect(status().isForbidden());
		mvc.perform(put("/parcels/{id}/verify", id).with(agent)).andExpect(status().isOk())
				.andExpect(jsonPath("$.verified").value(true)).andExpect(jsonPath("$.verifiedAt").isNotEmpty());
		mvc.perform(put("/parcels/{id}/verify", id).with(admin)).andExpect(status().isOk());
		assertEquals("agent", db.queryForObject("select verified_by from field where id=?", String.class, id));
		mvc.perform(get(URL).with(producer)).andExpect(jsonPath("$[0].verified").value(true));
		mvc.perform(get("/dashboard").with(user("super", "DIRECTION_SUPER_ADMIN")))
				.andExpect(status().isOk()).andExpect(jsonPath("$.pendingParcels").value(pending - 1));
		mvc.perform(put("/parcels/unknown/verify").with(agent)).andExpect(status().isNotFound());
	}

	@Test
	void producerCannotUseAdminOrRegistrationRoutes() throws Exception {
		var producer = user("producer", "PRODUCER");
		for (String url : List.of("/dashboard", "/producers", "/producers/id", "/users/id",
				"/parcels/pending", "/submissions/id", "/campaigns", "/directions/1/agents/id")) {
			mvc.perform(get(url).with(producer)).andExpect(status().isForbidden());
		}
		mvc.perform(post("/registration").with(producer)).andExpect(status().isForbidden());
		mvc.perform(get("/dashboard").with(user("agent","AGENT"))).andExpect(status().isForbidden());
	}

	@Test
	void onlySuperAdminManagesPermissionsAndSameProfileCanBeRevoked() throws Exception {
		var root = user("root", "DIRECTION_SUPER_ADMIN");
		var admin = user("admin", "DIRECTION_ADMIN", Set.of("CREATE_AGENT", "CREATE_SDDR", "CREATE_DIRECTION_USER"));
		String path = "/directions/1/users";
		String body = """
				{"firstName":"Test","lastName":"Admin","cni":"%s","profileCode":"DIRECTION_ADMIN"}
				""".formatted(UUID.randomUUID());
		mvc.perform(post(path).with(admin).contentType("application/json").content(body)).andExpect(status().isForbidden());
		mvc.perform(post("/suppliers").with(admin)).andExpect(status().isForbidden());
		mvc.perform(post("/sddrs/1/admins").with(admin)).andExpect(status().isForbidden());
		mvc.perform(post(path).with(root).contentType("application/json").content(body.replace("DIRECTION_ADMIN", "DIRECTION_SUPER_ADMIN")))
				.andExpect(status().isNotAcceptable());
		var result = mvc.perform(post(path).with(root).contentType("application/json").content(body))
				.andExpect(status().isCreated()).andExpect(jsonPath("$.roles.length()").value(5)).andReturn();
		var dto = (com.fasterxml.jackson.databind.node.ObjectNode) json.readTree(result.getResponse().getContentAsString());
		String url = path + "/" + dto.get("userId").asText();
		dto.putArray("roles").add("AGENT");
		mvc.perform(put(url).with(root).contentType("application/json").content(dto.toString())).andExpect(status().isNotAcceptable());
		dto.putArray("roles").add("CREATE_AGENT");
		mvc.perform(put(url).with(root).contentType("application/json").content(dto.toString())).andExpect(status().isOk());
		mvc.perform(get(url).with(root)).andExpect(jsonPath("$.roles.length()").value(1))
				.andExpect(jsonPath("$.roles[0]").value("CREATE_AGENT"));
		dto.putArray("roles");
		mvc.perform(put(url).with(root).contentType("application/json").content(dto.toString())).andExpect(status().isOk());
		mvc.perform(get(url).with(root)).andExpect(jsonPath("$.roles").isEmpty());
	}

	@Test
	void adminPermissionsAreIndependent() throws Exception {
		var reader = user("reader", "DIRECTION_ADMIN", Set.of("VIEW_PRODUCERS"));
		mvc.perform(get("/producers").with(reader)).andExpect(status().isOk());
		for (String url : List.of("/producers/id", "/parcels/id", "/parcels/id/verify", "/directions/1/agents", "/sddrs/1", "/submissions")) {
			mvc.perform(put(url).with(reader)).andExpect(status().isForbidden());
		}
		mvc.perform(get("/campaigns").with(reader)).andExpect(status().isForbidden());
		mvc.perform(get("/producers").with(user("other", "PRODUCER", Set.of("VIEW_PRODUCERS"))))
				.andExpect(status().isForbidden());
		var agents = user("manager", "DIRECTION_ADMIN", Set.of("CREATE_AGENT"));
		mvc.perform(put("/directions/1/agents").with(agents)).andExpect(status().isOk());
		mvc.perform(put("/sddrs/1/agents").with(agents)).andExpect(status().isOk());
		mvc.perform(put("/sddrs/1").with(agents)).andExpect(status().isForbidden());
	}

	static RequestPostProcessor user(String id, String role) {
		return user(id, role, role.equals("DIRECTION_ADMIN") ?
				Set.of("VIEW_STATISTICS", "VIEW_PRODUCERS", "EDIT_PRODUCERS", "EDIT_PARCELS", "VERIFY_PARCELS") :
				role.startsWith("DIRECTION_") ? Set.of() : Set.of(role));
	}

	static RequestPostProcessor user(String id, String role, Set<String> permissions) {
		var principal = new AuthorizationUserDTO(AccountEntity.builder().userId(id).build(),
				UserProfileDTO.builder().profile(ProfileDTO.builder().profileCode(role).build())
						.grantedAuthorities(permissions).build());
		return SecurityMockMvcRequestPostProcessors.authentication(
				new UsernamePasswordAuthenticationToken(principal, null, principal.getAuthorities()));
	}
}
