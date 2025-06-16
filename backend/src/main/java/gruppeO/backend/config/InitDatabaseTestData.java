
package gruppeO.backend.config;

import gruppeO.backend.Account.Account;
import gruppeO.backend.benutzerverwaltung.userprofile.CarClass;
import gruppeO.backend.benutzerverwaltung.UserService;
import gruppeO.backend.benutzerverwaltung.UserRepository;
import gruppeO.backend.benutzerverwaltung.User;
import gruppeO.backend.benutzerverwaltung.Role;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.boot.CommandLineRunner;
import gruppeO.backend.RideRequest.RideRequest;
import gruppeO.backend.RideRequest.RideRequestRepository;
import gruppeO.backend.RideRequest.RouteInfo;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Configuration
public class InitDatabaseTestData {

    private final PasswordEncoder passwordEncoder;
    private final UserService userservice;
    private final RideRequestRepository rideRequestRepository;
    private final RideHistoryTestData rideHistoryTestData;

    public InitDatabaseTestData(PasswordEncoder passwordEncoder, UserService userservice, RideRequestRepository rideRequestRepository, RideHistoryTestData rideHistoryTestData) {
        this.passwordEncoder = passwordEncoder;
        this.userservice = userservice;
        this.rideRequestRepository = rideRequestRepository;
        this.rideHistoryTestData = rideHistoryTestData;
    }

    @Bean
    CommandLineRunner initDatabase(UserRepository repo, UserRepository userRepository) {
        return args -> {
            if (userservice.getUserByUsername("Max").isEmpty()) {

                User newUser = new User();
                newUser.setUsername("Max");
                newUser.setPassword(passwordEncoder.encode("1234"));
                newUser.setEmail("max.sepdrivep@gmail.de");
                newUser.setFirstName("Max");
                newUser.setLastName("Mustermann");
                newUser.setBirthDate(LocalDate.parse("1999-04-20"));
                newUser.setRole(Role.CUSTOMER);
                newUser.setRating(3);
                newUser.setTotalRides(42);
                newUser.setProfilePictureFile("");
                newUser.setOtpVerified(true);
                newUser.setLastVerificationDate(LocalDateTime.now());

                Account account = new Account();
                account.setBalance(new BigDecimal(200));
                account.setUser(newUser);
                newUser.setAccount(account);

                userRepository.save(newUser);
            }


            if (userservice.getUserByUsername("Anna").isEmpty()) {

                User newUser = new User();
                newUser.setUsername("Anna");
                newUser.setPassword(passwordEncoder.encode("apfel"));
                newUser.setEmail("Anna@example.com");
                newUser.setFirstName("Anna");
                newUser.setLastName("Mustermann");
                newUser.setBirthDate(LocalDate.parse("1990-09-10"));
                newUser.setRole(Role.CUSTOMER);
                newUser.setRating(3);
                newUser.setTotalRides(20);
                newUser.setProfilePictureFile("");
                newUser.setOtpVerified(true);
                newUser.setLastVerificationDate(LocalDateTime.now());

                Account account = new Account();
                account.setBalance(new BigDecimal(20));
                account.setUser(newUser);
                newUser.setAccount(account);

                userRepository.save(newUser);
                
                // 51.455643, 7.011555, 50.937531, 6.960279
                RideRequest annasRide = new RideRequest(51.455643, 7.011555, 50.937531, 6.960279, CarClass.DELUXE, true, userservice.getUserByUsername("Anna").get());
                RouteInfo routeInfo = new RouteInfo();
                routeInfo.setDistance(TestRoute.distance);
                routeInfo.setDuration(TestRoute.duration);
                routeInfo.setRouteCoords(TestRoute.routeCoords);
               // annasRide.setRouteInfo(routeInfo);
                rideRequestRepository.save(annasRide);
            }

            if (userservice.getUserByUsername("Jack").isEmpty()) {

                User newUser = new User();
                newUser.setUsername("Jack");
                newUser.setPassword(passwordEncoder.encode("traube"));
                newUser.setEmail("jack@example.com");
                newUser.setFirstName("Jack");
                newUser.setLastName("Mustermann");
                newUser.setBirthDate(LocalDate.parse("1995-03-26"));
                newUser.setRole(Role.CUSTOMER);
                newUser.setRating(3);
                newUser.setTotalRides(42);
                newUser.setProfilePictureFile("");
                newUser.setOtpVerified(true);
                newUser.setLastVerificationDate(LocalDateTime.now());

                Account account = new Account();
                account.setBalance(new BigDecimal(100));
                account.setUser(newUser);
                newUser.setAccount(account);

                userRepository.save(newUser);
            }
            if (userservice.getUserByUsername("Timmy").isEmpty()) {

                User newUser = new User();
                newUser.setUsername("Timmy");
                newUser.setPassword(passwordEncoder.encode("tomate"));
                newUser.setEmail("timmy@example.com");
                newUser.setFirstName("Timmy");
                newUser.setLastName("Turner");
                newUser.setBirthDate(LocalDate.parse("2003-07-26"));
                newUser.setRole(Role.CUSTOMER);
                newUser.setRating(4);
                newUser.setTotalRides(23);
                newUser.setProfilePictureFile("");
                newUser.setOtpVerified(true);
                newUser.setLastVerificationDate(LocalDateTime.now());

                Account account = new Account();
                account.setBalance(new BigDecimal(30));
                account.setUser(newUser);
                newUser.setAccount(account);

                userRepository.save(newUser);
            }
            if (userservice.getUserByUsername("Jack").isEmpty()) {

                User newUser = new User();
                newUser.setUsername("Jack");
                newUser.setPassword(passwordEncoder.encode("traube"));
                newUser.setEmail("jack@example.com");
                newUser.setFirstName("Jack");
                newUser.setLastName("Mustermann");
                newUser.setBirthDate(LocalDate.parse("1995-03-26"));
                newUser.setRole(Role.CUSTOMER);
                newUser.setRating(3);
                newUser.setTotalRides(42);
                newUser.setProfilePictureFile("");
                newUser.setOtpVerified(true);
                newUser.setLastVerificationDate(LocalDateTime.now());

                Account account = new Account();
                account.setBalance(new BigDecimal(100));
                account.setUser(newUser);
                newUser.setAccount(account);

                userRepository.save(newUser);
            }
            if (userservice.getUserByUsername("Emmy").isEmpty()) {

                User newUser = new User();
                newUser.setUsername("Emmy");
                newUser.setPassword(passwordEncoder.encode("erdbeere"));
                newUser.setEmail("emmy@example.com");
                newUser.setFirstName("Emily");
                newUser.setLastName("Paris");
                newUser.setBirthDate(LocalDate.parse("1998-09-11"));
                newUser.setRole(Role.CUSTOMER);
                newUser.setRating(1);
                newUser.setTotalRides(18);
                newUser.setProfilePictureFile("");
                newUser.setOtpVerified(true);
                newUser.setLastVerificationDate(LocalDateTime.now());

                Account account = new Account();
                account.setBalance(new BigDecimal(120));
                account.setUser(newUser);
                newUser.setAccount(account);

                userRepository.save(newUser);
            }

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
                newUser.setOtpVerified(true);
                newUser.setLastVerificationDate(LocalDateTime.now());

                Account account = new Account();
                account.setBalance(new BigDecimal(100));
                account.setUser(newUser);
                newUser.setAccount(account);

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
                newUser.setOtpVerified(true);
                newUser.setLastVerificationDate(LocalDateTime.now());

                // Account anlegen und mit User verknüpfen
                Account account = new Account();
                account.setBalance(new BigDecimal(200));
                account.setUser(newUser);
                newUser.setAccount(account);

                // Jetzt nur den User speichern – dank Cascade wird auch Account gespeichert
                userRepository.save(newUser);
            }

            rideHistoryTestData.createTestData();
            if (userservice.getUserByUsername("Markus1320").isEmpty()) {

                User newUser = new User();
                newUser.setUsername("Markus1320");
                newUser.setPassword(passwordEncoder.encode("Password123"));
                newUser.setEmail("Markus@tohn.de");
                newUser.setFirstName("Markus");
                newUser.setLastName("Tohn");
                newUser.setBirthDate(LocalDate.parse("2001-11-08"));
                newUser.setRole(Role.DRIVER);
                newUser.setCarClass(CarClass.DELUXE);
                newUser.setRating(5);
                newUser.setTotalRides(21);
                newUser.setProfilePictureFile("");
                newUser.setOtpVerified(true);
                newUser.setLastVerificationDate(LocalDateTime.now());

                Account account = new Account();
                account.setBalance(new BigDecimal(200));
                account.setUser(newUser);
                newUser.setAccount(account);

                userRepository.save(newUser);
            }
            rideHistoryTestData.createTestData();
            if (userservice.getUserByUsername("Mr Bean").isEmpty()) {

                User newUser = new User();
                newUser.setUsername("Mr Bean");
                newUser.setPassword(passwordEncoder.encode("birne"));
                newUser.setEmail("mrBean@example.de");
                newUser.setFirstName("Bean");
                newUser.setLastName("Teddy");
                newUser.setBirthDate(LocalDate.parse("1988-03-01"));
                newUser.setRole(Role.DRIVER);
                newUser.setCarClass(CarClass.SMALL);
                newUser.setRating(5);
                newUser.setTotalRides(49);
                newUser.setProfilePictureFile("");
                newUser.setOtpVerified(true);
                newUser.setLastVerificationDate(LocalDateTime.now());

                Account account = new Account();
                account.setBalance(new BigDecimal(700));
                account.setUser(newUser);
                newUser.setAccount(account);

                userRepository.save(newUser);
            }

        };

    }
}
