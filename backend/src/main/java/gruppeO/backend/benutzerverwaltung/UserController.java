package gruppeO.backend.benutzerverwaltung;


import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;}
        static class SimpleUser {
            public String firstName;
            public String lastName;
            public String username;
            public String email;
            public String birthDate;
            public int rating;
            public int totalRides;

            public SimpleUser(String firstName, String lastName, String username, String email,
                              String birthDate, int rating, int totalRides) {
                this.firstName = firstName;
                this.lastName = lastName;
                this.username = username;
                this.email = email;
                this.birthDate = birthDate;
                this.rating = rating;
                this.totalRides = totalRides;
            }
        }


//    @GetMapping
//    public List<User> getUsers() {
//        return userService.getAllUsers();
//    }
        @GetMapping
        public List<SimpleUser> getUsers () {
            return List.of(
                    new SimpleUser("Max", "Mustermann", "maxmuster", "muster@gmail.com", "2000-01-01", 4, 7),
                    new SimpleUser("Erika", "Mustermann", "erikamuster", "erikamuster@gmail.com", "1998-06-15", 5, 5)
            );
        }
        @GetMapping("/email/{email}")
        public List<User> getUsersByEmail (@PathVariable String email){
            return userService.getUsersByEmail(email);
        }


        @PostMapping
        public User createUser (@RequestBody User user){
            return userService.createUser(user);
        }
    }
