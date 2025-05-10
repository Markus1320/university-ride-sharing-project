package gruppeO.backend.registration;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api/register")
@CrossOrigin(origins = "http://localhost:4200")
public class RegisterUserController {

	@Autowired
	RegisterUserService registerUserService;

	@PostMapping
	public ResponseEntity<String> registerUser(@RequestBody RegisterUserDto userData) {
		registerUserService.registerUser(userData);
		return ResponseEntity.ok(String.format("User %s registered succesfully", userData.username()));
	}
}
