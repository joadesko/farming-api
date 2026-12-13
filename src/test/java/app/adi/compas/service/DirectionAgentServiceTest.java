package app.adi.compas.service;

import app.adi.compas.dto.DirectionAgentDTO;
import app.adi.compas.dto.UserDTO;
import app.adi.compas.entity.AgentTypeEntity;
import app.adi.compas.entity.DirectionAgentEntity;
import app.adi.compas.entity.DirectionEntity;
import app.adi.compas.repository.AgentTypeRepository;
import app.adi.compas.repository.DirectionAgentRepository;
import app.adi.compas.repository.DirectionRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class DirectionAgentServiceTest {

	@Mock
	private DirectionRepository directionRepository;
	@Mock
	private DirectionAgentRepository directionAgentRepository;
	@Mock
	private AgentTypeRepository agentTypeRepository;
	@Mock
	private UserService userService;

	@InjectMocks
	private DirectionAgentService directionAgentService;

	@Test
	void updateDirectionAgentUpdatesExistingAssociation() {
		DirectionAgentEntity existing = DirectionAgentEntity.builder()
				.userId("agent-id")
				.directionId(7)
				.agentTypeId(1)
				.build();
		when(directionAgentRepository.findById("agent-id")).thenReturn(Optional.of(existing));
		when(directionRepository.findById(7)).thenReturn(Optional.of(DirectionEntity.builder().id(7).build()));
		when(agentTypeRepository.findById(2)).thenReturn(Optional.of(AgentTypeEntity.builder().id(2).build()));
		when(userService.updateUser(any(DirectionAgentDTO.class)))
				.thenReturn(UserDTO.builder().userId("agent-id").build());

		DirectionAgentDTO dto = DirectionAgentDTO.builder().directionId(7).agentTypeId(2).build();
		directionAgentService.updateDirectionAgent(7, "agent-id", dto);

		ArgumentCaptor<DirectionAgentEntity> captor = ArgumentCaptor.forClass(DirectionAgentEntity.class);
		verify(directionAgentRepository).save(captor.capture());
		assertSame(existing, captor.getValue());
	}

	@Test
	void retrieveDirectionAgentUsesDirectionAndAgentIds() {
		DirectionAgentDTO expected = DirectionAgentDTO.builder().directionId(7).userId("agent-id").build();
		when(directionAgentRepository.retrieveDirectionAgent(7, "agent-id")).thenReturn(expected);

		DirectionAgentDTO result = directionAgentService.retrieveDirectionAgent(7, "agent-id");

		assertSame(expected, result);
		verify(directionAgentRepository).retrieveDirectionAgent(7, "agent-id");
	}
}