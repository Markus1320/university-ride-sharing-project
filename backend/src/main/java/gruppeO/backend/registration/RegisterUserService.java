package gruppeO.backend.registration;

import java.time.LocalDate;


import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import gruppeO.backend.benutzerverwaltung.User;
import gruppeO.backend.benutzerverwaltung.Role;
import gruppeO.backend.benutzerverwaltung.UserRepository;

@Service
public class RegisterUserService {

    private final PasswordEncoder passwordEncoder;
    private final UserRepository userRepo;

    public RegisterUserService(PasswordEncoder passwordEncoder, UserRepository userRepo) {
        this.passwordEncoder = passwordEncoder;
        this.userRepo = userRepo;
    }

	public User registerUser(RegisterUserDto userData) {
		User newUser = new User();
		
		newUser.setUsername(userData.username());
		newUser.setEmail(userData.email());
		newUser.setPassword(passwordEncoder.encode(userData.password()));
		newUser.setFirstName(userData.firstName());
		newUser.setLastName(userData.lastName());

		newUser.setBirthDate(LocalDate.now());
		newUser.setProfilePictureFile("");
		
		Role role = Role.CUSTOMER;	
		newUser.setRole(role);

		newUser.setOtpVerified(true);
		userRepo.save(newUser);
		return newUser;
	}
}
