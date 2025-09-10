package app.adi.compas.rest;

import app.adi.compas.dto.UserDTO;
import app.adi.compas.service.UserService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Slf4j
@AllArgsConstructor
@Tag(name = "User Profile API")
public class UserProfileController {
	private final UserService userService;
	
	@GetMapping("/users/{userId}")
	public ResponseEntity<UserDTO> retrieveAgent(@PathVariable String userId) {
		return ResponseEntity.status(HttpStatus.OK).body(this.userService.retrieveUserProfileData(userId));
	}

	
}
