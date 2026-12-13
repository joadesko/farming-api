package app.adi.compas.service;

import app.adi.compas.dto.SddrUserDTO;
import app.adi.compas.entity.SddrEntity;
import app.adi.compas.exception.NotFoundException;
import app.adi.compas.repository.SddrRepository;
import app.adi.compas.repository.SddrUserRepository;
import app.adi.compas.repository.UserProfileRepository;
import app.adi.compas.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class SddrServiceTest {

	@Mock
	private SddrRepository sddrRepository;
	@Mock
	private UserService userService;
	@Mock
	private UserRepository userRepository;
	@Mock
	private SddrUserRepository sddrUserRepository;
	@Mock
	private UserProfileRepository userProfileRepository;

	@InjectMocks
	private SddrService sddrService;

	@Test
	void updateSddrAdminUserUpdatesSuperAdminOfRequestedSddr() {
		SddrUserDTO dto = SddrUserDTO.builder().userId("admin-id").build();
		when(sddrRepository.retrieveSddrAdminUser(any(), any())).thenReturn(
				SddrUserDTO.builder().userId("admin-id").build());

		assertSame(dto, sddrService.updateSddrAdminUser(7, dto));

		verify(userService).updateUser(dto);
	}

	@Test
	void updateSddrAdminUserRejectsAdminFromAnotherSddr() {
		SddrUserDTO dto = SddrUserDTO.builder().userId("admin-id").build();
		when(sddrRepository.retrieveSddrAdminUser(any(), any())).thenReturn(
				SddrUserDTO.builder().userId("other-admin-id").build());

		assertThrows(NotFoundException.class, () -> sddrService.updateSddrAdminUser(7, dto));
	}

	@Test
	void retrieveSddrAdminUsesSddrAndUserIds() {
		SddrUserDTO expected = SddrUserDTO.builder().userId("admin-id").build();
		when(sddrRepository.retrieveSddrUser(7, "admin-id", "SDDR_ADMIN")).thenReturn(expected);

		assertSame(expected, sddrService.retrieveSddrAdmin(7, "admin-id"));
		verify(sddrRepository).retrieveSddrUser(7, "admin-id", "SDDR_ADMIN");
	}

	@Test
	void updateSddrAdminRejectsAdminFromAnotherSddr() {
		SddrUserDTO dto = SddrUserDTO.builder().build();
		when(sddrRepository.retrieveSddrUser(7, "admin-id", "SDDR_ADMIN")).thenReturn(null);

		assertThrows(NotFoundException.class, () -> sddrService.updateSddrAdmin(7, "admin-id", dto));
	}

	@Test
	void updateSddrAdminUpdatesRequestedAdmin() {
		SddrUserDTO dto = SddrUserDTO.builder().build();
		when(sddrRepository.retrieveSddrUser(7, "admin-id", "SDDR_ADMIN"))
				.thenReturn(SddrUserDTO.builder().userId("admin-id").build());

		assertSame(dto, sddrService.updateSddrAdmin(7, "admin-id", dto));
		verify(userService).updateUser(dto);
	}

	@Test
	void retrieveSddrUsesUserId() {
		SddrEntity expected = SddrEntity.builder().id(7).build();
		when(sddrRepository.retrieveSddrByUserId("user-id")).thenReturn(Optional.of(expected));

		assertSame(expected.getId(), sddrService.retrieveSddrByUserId("user-id").getId());
		verify(sddrRepository).retrieveSddrByUserId("user-id");
	}

	@Test
	void retrieveSddrRejectsUserWithoutSddr() {
		when(sddrRepository.retrieveSddrByUserId("user-id")).thenReturn(Optional.empty());

		assertThrows(NotFoundException.class, () -> sddrService.retrieveSddrByUserId("user-id"));
	}
}
