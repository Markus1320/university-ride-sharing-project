package gruppeO.backend.registration;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;
import java.util.Optional;

import org.apache.commons.validator.routines.EmailValidator;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import gruppeO.backend.benutzerverwaltung.User;
import gruppeO.backend.Account.Account;
import gruppeO.backend.benutzerverwaltung.Role;
import gruppeO.backend.benutzerverwaltung.UserRepository;
import gruppeO.backend.benutzerverwaltung.userprofile.CarClass;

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
		
		EmailValidator emailValidator = EmailValidator.getInstance();
		if (!emailValidator.isValid(userData.email())) {
		    throw new IllegalArgumentException("Die E-Mail-Adresse ist nicht gültig!");     
		}

		foundUser = userRepo.findByEmail(userData.email());
		if (foundUser.isPresent()) {
		    throw new IllegalArgumentException("Die E-Mail-Adresse ist bereits registriert!");     
		}
		
		try {
			newUser.setBirthDate(LocalDate.parse(userData.birthDate()));
		} catch (DateTimeParseException e) {
			throw new IllegalArgumentException("Geburstdatum ist im falschen Format!");
		}

		if (newUser.getBirthDate().equals(LocalDate.now())) {
		    throw new IllegalArgumentException("Bitte geben Sie ihr Geburtsdatum an!");
		}
    
		if (userData.userRole().equals("Kunde")) {
		    newUser.setRole(Role.CUSTOMER);
		}

		else if (userData.userRole().equals("Fahrer")) {
		    newUser.setRole(Role.DRIVER);
		    if (userData.carClass().equals("Klein")) {
			newUser.setCarClass(CarClass.SMALL);
		    }
		    else if (userData.carClass().equals("Mittel")) {
			newUser.setCarClass(CarClass.MEDIUM);
		    }
		    else if (userData.carClass().equals("Deluxe")) {
			newUser.setCarClass(CarClass.DELUXE);
		    }
		    else {
			throw new IllegalArgumentException("Bitte gib eine Fahrzeugklasse an!");
		    }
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

		newUser.setLastVerificationDate(LocalDateTime.now().minusDays(1));
		newUser.setOtpVerified(false);

		Account account = new Account();
                account.setBalance(new BigDecimal(200));
                account.setUser(newUser);
                newUser.setAccount(account);

		userRepo.save(newUser);
		return newUser.getUsername();
	}
}
