package gruppeO.backend.registration;

import java.util.Set;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validator;



@RestController
@RequestMapping("/api/register")
@CrossOrigin(origins = "http://localhost:4200")
public class RegisterUserController {

	private final RegisterUserService registerUserService;
	private final Validator validator;

	public RegisterUserController(RegisterUserService registerUserService, Validator validator) {
		this.registerUserService = registerUserService;
		this.validator = validator;
	}

	@PostMapping
	public ResponseEntity<String> registerUser(@RequestBody RegisterUserDto userData) {
		Set<ConstraintViolation<RegisterUserDto>> violations = validator.validate(userData);

		String errorMessage = "";
		for (ConstraintViolation<RegisterUserDto> violation: violations) {
			errorMessage = errorMessage + violation.getMessage() + "\n ";
		}

		if (!errorMessage.equals("")) {
			return ResponseEntity.badRequest().body(errorMessage);
		}
		try {
			String registeredUsername = registerUserService.registerUser(userData);
			return ResponseEntity.ok(registeredUsername + "wurde erfolgreich registriert!");
		} catch (IllegalArgumentException e) {
			return ResponseEntity.badRequest().body(e.getMessage());
		}
	}
}
