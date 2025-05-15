
package gruppeO.backend.benutzerverwaltung;

import gruppeO.backend.benutzerverwaltung.userprofile.CarClass;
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
                repo.save(new User("sarah", "sarah@example.com", "Sarah", "Mustermann", Role.DRIVER, LocalDate.now(), "", 3.0, 5, 4.3, CarClass.DELUXE));


            //
            // if (userservice.getUserByUsername("erikamuster").isEmpty())
            //     repo.save(new User("erikamuster", "erikamuster@gmail.com", "Erika", "Mustermann", null, LocalDate.now(),
            //             null, 0, 0, 0));
            // if (userservice.getUserByUsername("maxmuster").isEmpty())
            //     repo.save(new User("maxmuster", "maxmuster@gmail.com", "Max", "Mustermann", null, LocalDate.now(), null,
            //             0,
            //             0, 0));
        };
    }
}
