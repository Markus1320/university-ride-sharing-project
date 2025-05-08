
package gruppeO.backend.benutzerverwaltung;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.boot.CommandLineRunner;

import java.time.LocalDate;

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
                repo.save(new User("Max", "max.sepdrive@gmail.com", passwordEncoder.encode("1234"), true));

            if (userservice.getUserByUsername("Anna").isEmpty())
                repo.save(new User("Anna", "anna@example.com", passwordEncoder.encode("apfel"), true));

            if (userservice.getUserByUsername("Jack").isEmpty())
                repo.save(new User("Jack", "jack@example.com", passwordEncoder.encode("traube"), false));


            if (userservice.getUserByUsername("erikamuster").isEmpty())
                repo.save(new User("erikamuster", "erikamuster@gmail.com", "Erika", "Mustermann", null, LocalDate.now(),
                        null, 0, 0, 0));
            if (userservice.getUserByUsername("maxmuster").isEmpty())
                repo.save(new User("maxmuster", "maxmuster@gmail.com", "Max", "Mustermann", null, LocalDate.now(), null,
                        0,
                        0, 0));
        };
    }
}
