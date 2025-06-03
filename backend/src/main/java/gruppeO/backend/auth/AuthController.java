package gruppeO.backend.auth;

import gruppeO.backend.benutzerverwaltung.User;
import gruppeO.backend.benutzerverwaltung.UserDTO;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:4200")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public ResponseEntity<UserDTO> login(@RequestBody LoginRequest request) {
        return authService.login(request.getUsername(), request.getPassword());
    }


    @PostMapping("/logout")
    public ResponseEntity<String> logout(Principal principal) {
        return authService.logout(principal);
    }

//    @PostMapping("/login")
//    public ResponseEntity<String> login(@RequestBody LoginRequest request) {
//        return authService.login(request.getEmail(), request.getPassword());
//    }

    @PostMapping("/verify-otp")
    public ResponseEntity<String> verifyOtp(@RequestBody OtpRequest request) {
        return authService.verifyOtp(request.getUsername(), request.getOtp());

    }

//    @PostMapping("/verify-otp")
//    public ResponseEntity<String> verifyOtp(@RequestParam String email,
//                                            @RequestParam String otpCode) {
//        return authService.verifyOtp(email, otpCode);
//    }

    @PostMapping("/send-otp")
    public ResponseEntity<String> sendOtp(@RequestParam String username) {
        return authService.sendOtp(username);
    }
}
