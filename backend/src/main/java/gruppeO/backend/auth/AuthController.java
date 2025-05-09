package gruppeO.backend.auth;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:4200")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestParam String email,
                                        @RequestParam String password) {
        return authService.login(email, password);
    }

    @PostMapping("/verify-otp")
    public ResponseEntity<String> verifyOtp(@RequestBody OtpRequest request) {
        return authService.verifyOtp(request.getEmail(), request.getOtp());

    }

//    @PostMapping("/verify-otp")
//    public ResponseEntity<String> verifyOtp(@RequestParam String email,
//                                            @RequestParam String otpCode) {
//        return authService.verifyOtp(email, otpCode);
//    }

    @PostMapping("/send-otp")
    public ResponseEntity<String> sendOtp(@RequestParam String email) {
        return authService.sendOtp(email);
    }
}
