
package gruppeO.backend.benutzerverwaltung;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.boot.CommandLineRunner;

@Configuration
public class InitDatabaseTestData {
    @Bean
    CommandLineRunner initDatabase(UserRepository repo) {
        return args -> {
            repo.save(new User("Max", "max@example.com", "secret"));
            repo.save(new User("Anna", "anna@example.com", "secret"));
        };
    }
}
