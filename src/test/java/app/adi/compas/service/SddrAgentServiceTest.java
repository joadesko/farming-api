package app.adi.compas.service;

import app.adi.compas.constant.UserSortedColumn;
import app.adi.compas.dto.SddrAgentCriteriaDTO;
import app.adi.compas.dto.SddrAgentDTO;
import app.adi.compas.dto.SddrAgentPageDTO;
import app.adi.compas.dto.UserDTO;
import app.adi.compas.entity.AgentTypeEntity;
import app.adi.compas.entity.SddrAgentEntity;
import app.adi.compas.entity.SddrEntity;
import app.adi.compas.entity.UserEntity;
import app.adi.compas.exception.NotFoundException;
import app.adi.compas.repository.AgentTypeRepository;
import app.adi.compas.repository.SddrAgentRepository;
import app.adi.compas.repository.SddrRepository;
import app.adi.compas.pagination.Order;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class SddrAgentServiceTest {

	@Mock
	private SddrRepository sddrRepository;
	@Mock
	private SddrAgentRepository sddrAgentRepository;
	@Mock
	private AgentTypeRepository agentTypeRepository;
	@Mock
	private UserService userService;

	@InjectMocks
	private SddrAgentService sddrAgentService;

	@Test
	void createSddrAgentCreatesAgentWithRequestedType() {
		when(sddrRepository.findById(7)).thenReturn(Optional.of(SddrEntity.builder().id(7).build()));
		when(agentTypeRepository.findById(2)).thenReturn(Optional.of(AgentTypeEntity.builder().id(2).name("Interne").build()));
		when(userService.createUser(any(), any(), any())).thenReturn(UserEntity.builder().userId("agent-id").build());

		SddrAgentDTO result = sddrAgentService.createSddrAgent(7,
				SddrAgentDTO.builder().agentTypeId(2).build());

		assertEquals("agent-id", result.getUserId());
		assertEquals(7, result.getSddrId());
		verify(sddrAgentRepository).save(any());
	}

	@Test
	void createSddrAgentRejectsUnknownSddr() {
		when(sddrRepository.findById(99)).thenReturn(Optional.empty());

		assertThrows(NotFoundException.class, () -> sddrAgentService.createSddrAgent(99,
				SddrAgentDTO.builder().agentTypeId(2).build()));
	}

	@Test
	void updateSddrAgentUpdatesExistingAssociation() {
		SddrAgentEntity existing = SddrAgentEntity.builder()
				.userId("agent-id")
				.sddrId(7)
				.agentTypeId(1)
				.build();
		when(sddrRepository.findById(7)).thenReturn(Optional.of(SddrEntity.builder().id(7).build()));
		when(sddrAgentRepository.findById("agent-id")).thenReturn(Optional.of(existing));
		when(agentTypeRepository.findById(2)).thenReturn(Optional.of(AgentTypeEntity.builder().id(2).build()));
		when(userService.updateUser(any(SddrAgentDTO.class)))
				.thenReturn(UserDTO.builder().userId("agent-id").build());

		SddrAgentDTO dto = SddrAgentDTO.builder().agentTypeId(2).build();
		sddrAgentService.updateSddrAgent(7, "agent-id", dto);

		verify(sddrAgentRepository).save(existing);
		assertEquals(7, dto.getSddrId());
		assertEquals("agent-id", dto.getUserId());
	}

	@Test
	void retrieveSddrAgentUsesSddrAndAgentIds() {
		SddrAgentDTO expected = SddrAgentDTO.builder().sddrId(7).userId("agent-id").build();
		when(sddrAgentRepository.retrieveSddrAgent(7, "agent-id")).thenReturn(expected);

		SddrAgentDTO result = sddrAgentService.retrieveSddrAgent(7, "agent-id");

		assertEquals(expected, result);
		verify(sddrAgentRepository).retrieveSddrAgent(7, "agent-id");
	}

	@Test
	void retrieveAllSddrAgentsReturnsPagedResults() {
		SddrAgentPageDTO agent = SddrAgentPageDTO.builder().sddrId(7).userId("agent-id").build();
		when(sddrAgentRepository.retrieveAllSddrAgents(any(SddrAgentCriteriaDTO.class), any(Pageable.class)))
				.thenReturn(new PageImpl<>(java.util.List.of(agent)));

		var result = sddrAgentService.retrieveAllSddrAgents(new SddrAgentCriteriaDTO(7, null),
				UserSortedColumn.FIRST_NAME, Order.ASC, 0, 10);

		assertEquals(1, result.totalElements());
		assertEquals(agent, result.results().get(0));
		ArgumentCaptor<SddrAgentCriteriaDTO> criteriaCaptor = ArgumentCaptor.forClass(SddrAgentCriteriaDTO.class);
		verify(sddrAgentRepository).retrieveAllSddrAgents(criteriaCaptor.capture(), any(Pageable.class));
		assertEquals(7, criteriaCaptor.getValue().getSddrId());
	}
}