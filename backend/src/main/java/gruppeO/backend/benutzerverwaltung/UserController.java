package gruppeO.backend.benutzerverwaltung;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "http://localhost:4200")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }


    //Zum Aufrufen von Benutzerprofilen
    @GetMapping("/profile/{username}")
    public ResponseEntity<UserDTO> getUserProfileByUsername(@PathVariable String username) {
        return ResponseEntity.ok(userService.getUserProfileByUsername(username));
    }

    @GetMapping("/all")
    public List<UserDTO> getAllUserProfiles() {
        return userService.getAllUserProfiles();
    }


    //@GetMapping("/all")
    //public List<User> getAllUsers() {
    //    return userService.getAllUsers();
    //}


    @GetMapping("/email/{email}")
    public List<User> getUsersByEmail(@PathVariable String email) {
        return userService.getUsersByEmail(email);
    }

    @GetMapping("/{userId}")
    public ResponseEntity<UserDTO> getUserById(@PathVariable long userId) {
        UserDTO userDTO = userService.getUserByID(userId);
        return ResponseEntity.ok(userDTO);
    }

    @PostMapping
    public User createUser(@RequestBody User user) {
        return userService.createUser(user);
    }

    @GetMapping("/me")
    public Optional<User> getCurrentUser(Principal principal) {
        if (principal == null) {
            return null;
        }
        return userService.getUserByUsername(principal.getName());
    }
}
