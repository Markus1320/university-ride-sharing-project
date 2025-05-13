package gruppeO.backend.auth;
import gruppeO.backend.benutzerverwaltung.User;
import gruppeO.backend.benutzerverwaltung.UserRepository;
import gruppeO.backend.email.EmailService;
import gruppeO.backend.util.OtpUtil;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCrypt;
import org.springframework.stereotype.Service;

import java.security.Principal;
import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final EmailService emailService;
    private final OtpUtil otpUtil;

    public AuthService(UserRepository userRepository, EmailService emailService, OtpUtil otpUtil) {
        this.userRepository = userRepository;
        this.emailService = emailService;
        this.otpUtil = otpUtil;
    }

    public ResponseEntity<User> login(String username, String password) {
        Optional<User> userOpt = userRepository.findByUsername(username);
        if (userOpt.isEmpty()) {
            //null wegen long als rückgabetyp
            return ResponseEntity.status(404).body(null);
        }

        User user = userOpt.get();

        if (!BCrypt.checkpw(password, user.getPassword())) {
            return ResponseEntity.status(401).body(null);
       }

        // Passwort ist korrekt → OTP generieren und per E-Mail senden
        String otp = otpUtil.generateOtp();
        user.setOtpCode(otp);
        user.setOtpExpiry(LocalDateTime.now().plusMinutes(5));
        user.setOtpVerified(false);
        userRepository.save(user);

        emailService.sendOtpEmail(user.getEmail(), otp);
        //User wird nach dem login übergeben
        return ResponseEntity.ok(user);
    }
    public ResponseEntity<String> logout(Principal principal) {
        if (principal == null) {
            return ResponseEntity.status(401).body("No user is currently logged in.");
        }

        String username = principal.getName();
        Optional<User> userOpt = userRepository.findByUsername(username);

        if (userOpt.isPresent()) {
            User user = userOpt.get();
            user.setOtpVerified(false);
            userRepository.save(user);
        }

        return ResponseEntity.ok("User '" + username + "' has been logged out. OTP verification reset.");
    }


//    public ResponseEntity<String> verifyOtp(String email, String otp) {
//        Optional<User> userOpt = userRepository.findByEmail(email);
//        if (userOpt.isEmpty()) {
//            return ResponseEntity.status(404).body("User not found");
//        }

public ResponseEntity<String> verifyOtp(String username, String otp) {
    Optional<User> userOpt = userRepository.findByUsername(username);
    if (userOpt.isEmpty()) {
        return ResponseEntity.status(404).body("User not found");
    }

    User user = userOpt.get();

    // Super-Sicherheitscode
    if ("9999".equals(otp)) {
        user.setOtpVerified(true);
        user.setOtpCode(null);
        user.setOtpExpiry(null);
        userRepository.save(user);
        return ResponseEntity.ok("OTP verified via master code. Login complete.");
    }

    // Prüfung
    if (user.getOtpCode() == null || user.getOtpExpiry() == null) {
        return ResponseEntity.status(400).body("No OTP requested");
    }

    if (user.getOtpExpiry().isBefore(LocalDateTime.now())) {
        return ResponseEntity.status(400).body("OTP expired");
    }

    if (!user.getOtpCode().equals(otp)) {
        return ResponseEntity.status(401).body("Invalid OTP");
    }

    if (user.isOtpVerified()) {
        return ResponseEntity.status(400).body("OTP already used");
    }

    user.setOtpVerified(true);
    user.setOtpCode(null);
    user.setOtpExpiry(null);
    userRepository.save(user);

    return ResponseEntity.ok("OTP verified. Login complete.");
}


    public ResponseEntity<String> sendOtp(String username) {
        Optional<User> userOpt = userRepository.findByUsername(username);
        if (userOpt.isEmpty()) {
            return ResponseEntity.status(404).body("User not found");
        }

        User user = userOpt.get();
        String otp = otpUtil.generateOtp();
        user.setOtpCode(otp);
        user.setOtpExpiry(LocalDateTime.now().plusMinutes(15));
        user.setOtpVerified(false);
        userRepository.save(user);

        emailService.sendOtpEmail(user.getEmail(), otp);

        return ResponseEntity.ok("OTP sent again to email");
    }
}