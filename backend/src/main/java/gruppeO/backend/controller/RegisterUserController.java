package gruppeO.backend.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import gruppeO.backend.benutzerverwaltung.User;
import gruppeO.backend.dto.RegisterUserDto;
import gruppeO.backend.service.RegisterUserService;

@RestController
@RequestMapping("/api/register")
public class RegisterUserController {

	@Autowired
	RegisterUserService registerUserService;

	@PostMapping
	public User registerUser(@RequestBody RegisterUserDto userData) {
		return registerUserService.registerUser(userData);
	}
}
