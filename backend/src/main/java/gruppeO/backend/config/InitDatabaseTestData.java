
package gruppeO.backend.config;

import gruppeO.backend.Account.Account;
import gruppeO.backend.Account.AccountRepository;
import gruppeO.backend.benutzerverwaltung.userprofile.CarClass;
import gruppeO.backend.benutzerverwaltung.UserService;
import gruppeO.backend.benutzerverwaltung.UserRepository;
import gruppeO.backend.benutzerverwaltung.User;
import gruppeO.backend.benutzerverwaltung.Role;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.boot.CommandLineRunner;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Configuration
public class InitDatabaseTestData {

    private final PasswordEncoder passwordEncoder;
    private final UserService userservice;

    public InitDatabaseTestData(PasswordEncoder passwordEncoder, UserService userservice) {
        this.passwordEncoder = passwordEncoder;
        this.userservice = userservice;
    }

    @Bean
    CommandLineRunner initDatabase(UserRepository repo, UserRepository userRepository, AccountRepository accountRepository) {
        return args -> {
            if (userservice.getUserByUsername("Max").isEmpty())
                repo.save(new User("Max", "max.sepdrive@gmail.com", passwordEncoder.encode("1234"), "Max", "Mustermann", LocalDate.now(), Role.CUSTOMER, "", true, LocalDateTime.now()));

            if (userservice.getUserByUsername("Anna").isEmpty())
                repo.save(new User("Anna", "Anna@example.com", passwordEncoder.encode("apfel"), "Anna", "Mustermann", LocalDate.now(), Role.CUSTOMER, "", true, LocalDateTime.now()));

            if (userservice.getUserByUsername("Jack").isEmpty())
                repo.save(new User("Jack", "jack@example.com", passwordEncoder.encode("traube"), "Jack", "Mustermann", LocalDate.now(), Role.CUSTOMER, "", true, LocalDateTime.now()));


            if (userservice.getUserByUsername("Lisa").isEmpty()) {
                User newUser = new User();
                newUser.setUsername("Lisa");
                newUser.setPassword(passwordEncoder.encode("traube"));
                newUser.setEmail("lisa-sep@gmail.de");
                newUser.setFirstName("Lisa");
                newUser.setLastName("Mustermann");
                newUser.setBirthDate(LocalDate.parse("2003-03-04"));
                newUser.setRole(Role.DRIVER);
                newUser.setCarClass(CarClass.DELUXE);
                newUser.setRating(3);
                newUser.setTotalRides(42);
                newUser.setProfilePictureFile("");
                repo.save(newUser);
            }

            if (userservice.getUserByUsername("Lana").isEmpty()) {

                User newUser = new User();
                newUser.setUsername("Lana");
                newUser.setPassword(passwordEncoder.encode("mandarine"));
                newUser.setEmail("lana-sep@gmail.de");
                newUser.setFirstName("Lana");
                newUser.setLastName("Mustermann");
                newUser.setBirthDate(LocalDate.parse("2003-03-04"));
                newUser.setRole(Role.DRIVER);
                newUser.setCarClass(CarClass.DELUXE);
                newUser.setRating(3);
                newUser.setTotalRides(42);
                newUser.setProfilePictureFile("");

                // Account anlegen und mit User verknüpfen
                Account account = new Account();
                account.setBalance(new BigDecimal(200));
                account.setUser(newUser);
                newUser.setAccount(account);

                // Jetzt nur den User speichern – dank Cascade wird auch Account gespeichert
                userRepository.save(newUser);
            }
        };
    }
}
