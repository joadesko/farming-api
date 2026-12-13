package app.adi.compas.service;

import app.adi.compas.dto.DirectionUserDTO;
import app.adi.compas.exception.NotFoundException;
import app.adi.compas.repository.DirectionRepository;
import app.adi.compas.repository.DirectionUserRepository;
import app.adi.compas.repository.UserProfileRepository;
import app.adi.compas.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;

@ExtendWith(MockitoExtension.class)
class DirectionServiceTest {

	@Mock
	private DirectionRepository directionRepository;
	@Mock
	private UserService userService;
	@Mock
	private UserRepository userRepository;
	@Mock
	private DirectionUserRepository directionUserRepository;
	@Mock
	private UserProfileRepository userProfileRepository;

	@InjectMocks
	private DirectionService directionService;

	@Test
	void createDirectionUserRejectsUnknownDirection() {
		when(directionRepository.findById(99)).thenReturn(Optional.empty());

		assertThrows(NotFoundException.class,
				() -> directionService.createDirectionUser(99, new DirectionUserDTO()));
	}

	@Test
	void updateDirectionUserRejectsUserFromAnotherDirection() {
		when(directionUserRepository.existsByUserIdAndDirectionId("user-id", 7)).thenReturn(false);

		assertThrows(NotFoundException.class,
				() -> directionService.updateDirectionUser(7, "user-id", new DirectionUserDTO()));
	}

	@Test
	void retrieveDirectionUserChecksDirectionMembership() {
		DirectionUserDTO expected = DirectionUserDTO.builder().userId("user-id").build();
		when(directionUserRepository.retrieveDirectionUser(7, "user-id")).thenReturn(expected);

		assertSame(expected, directionService.retrieveDirectionUser(7, "user-id"));
		verify(directionUserRepository).retrieveDirectionUser(7, "user-id");
	}
}