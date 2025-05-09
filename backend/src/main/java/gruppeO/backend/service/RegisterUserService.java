package gruppeO.backend.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import gruppeO.backend.benutzerverwaltung.User;
import gruppeO.backend.benutzerverwaltung.UserRepository;
import gruppeO.backend.dto.RegisterUserDto;

@Service
public class RegisterUserService {

    private final PasswordEncoder passwordEncoder;
    private final UserRepository userRepo;

    public RegisterUserService(PasswordEncoder passwordEncoder, UserRepository userRepo) {
        this.passwordEncoder = passwordEncoder;
        this.userRepo = userRepo;
    }

	public User registerUser(RegisterUserDto userData) {
		User newUser = new User(userData.username(), 
					userData.email(), 
					passwordEncoder.encode(userData.password()),
					userData.firstName(),
					userData.lastName(),
					userData.birthDate(),
					userData.userRole(),
					userData.profilePictureFile(),
					true);
		userRepo.save(newUser);
		return newUser;
	}
}
