package gruppeO.backend.registration;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Optional;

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

	public String registerUser(RegisterUserDto userData) {

		User newUser = new User();

		Optional<User> foundUser= userRepo.findByUsername(userData.username());
		if (foundUser.isPresent()) {
		    throw new IllegalArgumentException("Der Username existiert bereits!");     
		}

		foundUser = userRepo.findByEmail(userData.email());
		if (foundUser.isPresent()) {
		    throw new IllegalArgumentException("Die E-Mail-Adresse ist bereits registriert!");     
		}
		
		if (userData.password() == null || userData.password().isEmpty()) {
		    throw new IllegalArgumentException("Das Passwort darf nicht leer sein!");     
		}	

		if (userData.firstName() == null || userData.firstName().isEmpty()) {
		    throw new IllegalArgumentException("Bitte geben Sie einen Vornamen an!");     
		}	

		if (userData.lastName() == null || userData.lastName().isEmpty()) {
		    throw new IllegalArgumentException("Bitte geben Sie einen Nachnamen an!");     
		}	

		try {
			newUser.setBirthDate(LocalDate.parse(userData.birthDate()));
		} catch (DateTimeParseException e) {
			throw new IllegalArgumentException("Geburstdatum ist im falschen Format!");
		}
    
		if (userData.userRole() == null ) {
		    throw new IllegalArgumentException("Keine Rolle angegeben!");
		}
		if (userData.userRole().equals("Kunde")) {
		    newUser.setRole(Role.CUSTOMER);
		}
		else if (userData.userRole().equals("Fahrer")) {
		    newUser.setRole(Role.DRIVER);
		}
		else {
		    throw new IllegalArgumentException("Eine ungültige Rolle angegeben!");
		}

		newUser.setUsername(userData.username());
		newUser.setEmail(userData.email());
		newUser.setPassword(passwordEncoder.encode(userData.password()));
		newUser.setFirstName(userData.firstName());
		newUser.setLastName(userData.lastName());
		newUser.setProfilePictureFile(userData.profilePictureFile());
		newUser.setOtpVerified(false);

		userRepo.save(newUser);
		return newUser.getUsername();
	}
}
