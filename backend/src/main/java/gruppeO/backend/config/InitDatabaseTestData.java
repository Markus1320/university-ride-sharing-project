
package gruppeO.backend.config;

import gruppeO.backend.benutzerverwaltung.userprofile.CarClass;
import gruppeO.backend.benutzerverwaltung.UserService;
import gruppeO.backend.benutzerverwaltung.UserRepository;
import gruppeO.backend.benutzerverwaltung.User;
import gruppeO.backend.benutzerverwaltung.Role;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.boot.CommandLineRunner;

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
    CommandLineRunner initDatabase(UserRepository repo) {
        return args -> {
            if (userservice.getUserByUsername("Max").isEmpty())
                repo.save(new User("Max", "max.sepdrive@gmail.com", passwordEncoder.encode("1234"), "Max", "Mustermann", LocalDate.now(), Role.CUSTOMER, "", true, LocalDateTime.now()));

            if (userservice.getUserByUsername("Anna").isEmpty())
                repo.save(new User("Anna", "Anna@example.com", passwordEncoder.encode("apfel"), "Anna", "Mustermann", LocalDate.now(), Role.CUSTOMER, "", true, LocalDateTime.now()));

            if (userservice.getUserByUsername("Jack").isEmpty())
                repo.save(new User("Jack", "jack@example.com", passwordEncoder.encode("traube"), "Jack", "Mustermann", LocalDate.now(), Role.CUSTOMER, "", true, LocalDateTime.now()));


            if (userservice.getUserByUsername("Sarah").isEmpty())
                repo.save(new User("Sarah", "sarah@example.com", "Sarah", "Mustermann", Role.DRIVER, LocalDate.now(), "", 3.0, 5, 4.3, CarClass.DELUXE));

        };
    }
}
