
package gruppeO.backend.benutzerverwaltung;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.boot.CommandLineRunner;

import java.time.LocalDate;

@Configuration
public class InitDatabaseTestData {

    private final PasswordEncoder passwordEncoder;

    public InitDatabaseTestData(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
    }

    @Bean
    CommandLineRunner initDatabase(UserRepository repo) {
        return args -> {
            repo.save(new User("Max", "max.sepdrive@gmail.com", passwordEncoder.encode("1234")));
            repo.save(new User("Anna", "anna@example.com", passwordEncoder.encode("1234")));
            repo.save(new User("erikamuster", "erikamuster@gmail.com", "Erika", "Mustermann", null, LocalDate.now(),
                    null, 0, 0));
            repo.save(new User("maxmuster", "maxmuster@gmail.com", "Max", "Mustermann", null, LocalDate.now(), null, 0,
                    0));
        };
    }
}
