package gruppeO.backend.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import gruppeO.backend.benutzerverwaltung.User;
import gruppeO.backend.benutzerverwaltung.UserRepository;
import gruppeO.backend.dto.RegisterUserDto;

@Service
public class RegisterUserService {

	@Autowired
	private UserRepository userRepo;

	public User registerUser(RegisterUserDto userData) {
		User newUser = new User(userData.getUsername(), userData.getEmail(), userData.getPassword());
		userRepo.save(newUser);
		return newUser;
	}
}
