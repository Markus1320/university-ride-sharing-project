
package gruppeO.backend.benutzerverwaltung;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.boot.CommandLineRunner;

import java.util.List;

@Configuration
public class InitDatabaseTestData {

    private final PasswordEncoder passwordEncoder;

    public InitDatabaseTestData(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
    }

//    @Bean
//    CommandLineRunner initDatabase(UserRepository repo) {
//        return args -> {
//            List<User> maxUsers = repo.findAllByEmail("max.sepdrive@gmail.com");
//            if (maxUsers.size() > 1) {
//                System.out.println("WARNUNG: Mehrere Benutzer mit der E-Mail 'max.sepdrive@gmail.com' vorhanden!");
//            }
//            if (repo.findByEmail("max.sepdrive@gmail.com").isEmpty()) {
//                repo.save(new User("Max", "max.sepdrive@gmail.com", passwordEncoder.encode("1234")));
//            }
//
//            if (repo.findByEmail("anna@example.com").isEmpty()) {
//                repo.save(new User("Anna", "anna@example.com", passwordEncoder.encode("1234")));
//            }
//            repo.save(new User("Max", "max.sepdrive@gmail.com", passwordEncoder.encode("1234")));
//            repo.save(new User("Anna", "anna@example.com", passwordEncoder.encode("1234")));
//        };
//    }
}
