package gruppeO.backend.auth;

import gruppeO.backend.benutzerverwaltung.User;
import gruppeO.backend.benutzerverwaltung.UserDTO;
import gruppeO.backend.benutzerverwaltung.UserRepository;
import gruppeO.backend.benutzerverwaltung.UserService;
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
    private final UserService userService;


    public AuthService(UserRepository userRepository,
                       EmailService emailService,
                       OtpUtil otpUtil, UserService userService) {
        this.userRepository = userRepository;
        this.emailService = emailService;
        this.otpUtil = otpUtil;
        this.userService = userService;
    }

    public ResponseEntity<UserDTO> login(String username, String password) {
        Optional<User> userOpt = userRepository.findByUsername(username);
        if (userOpt.isEmpty()) {
            //null wegen long als rückgabetyp
            return ResponseEntity.status(404).body(null);
        }

        User user = userOpt.get();

        if (!BCrypt.checkpw(password, user.getPassword())) {
            return ResponseEntity.status(401).body(null);
       }

        // Passwort ist korrekt - OTP generieren und per E-Mail senden
        String otp = otpUtil.generateOtp();
        user.setOtpCode(otp);
        user.setOtpExpiry(LocalDateTime.now().plusMinutes(15));
        user.setOtpVerified(false);
        userRepository.save(user);

        // emailService.sendOtpEmail(user.getEmail(), otp);
        //User wird nach dem login übergeben
        return ResponseEntity.ok(userService.toDTO(user));
    }
    public ResponseEntity<String> logout(Principal principal) {
        if (principal == null) {
            return ResponseEntity.status(401).body("Zurzeit ist kein Nutzer eingeloggt.");
        }

        String username = principal.getName();
        Optional<User> userOpt = userRepository.findByUsername(username);

        if (userOpt.isPresent()) {
            User user = userOpt.get();
            user.setOtpVerified(false);
            userRepository.save(user);
        }

        return ResponseEntity.ok("Benutzer '" + username + "' wurde ausgeloggt. OTP-Verifizierung wurde zurückgesetzt.");
    }


//    public ResponseEntity<String> verifyOtp(String email, String otp) {
//        Optional<User> userOpt = userRepository.findByEmail(email);
//        if (userOpt.isEmpty()) {
//            return ResponseEntity.status(404).body("User not found");
//        }

public ResponseEntity<String> verifyOtp(String username, String otp) {
    Optional<User> userOpt = userRepository.findByUsername(username);
    if (userOpt.isEmpty()) {
        return ResponseEntity.status(404).body("Benutzer wurde nicht gefunden");
    }

    User user = userOpt.get();

    // Super-Sicherheitscode
    if ("9999".equals(otp)) {
        user.setOtpVerified(true);
        user.setOtpCode(null);
        user.setOtpExpiry(null);
        userRepository.save(user);
        return ResponseEntity.ok("OTP über Supercode verifiziert. Login erfolgreich.");
    }

    // Prüfung
    if (user.getOtpCode() == null || user.getOtpExpiry() == null) {
        return ResponseEntity.status(400).body("Es wurde kein OTP angefordert");
    }

    if (user.getOtpExpiry().isBefore(LocalDateTime.now())) {
        return ResponseEntity.status(400).body("OTP abgelaufen.");
    }

    if (!user.getOtpCode().equals(otp)) {
        return ResponseEntity.status(401).body("OTP ist ungültig.");
    }

    if (user.isOtpVerified()) {
        return ResponseEntity.status(400).body("OTP wurde bereits verwendet.");
    }

    user.setOtpVerified(true);
    user.setOtpCode(null);
    user.setOtpExpiry(null);
    userRepository.save(user);

    return ResponseEntity.ok("OTP erfolgreich verifiziert. Login abgeschlossen.");
}


    public ResponseEntity<String> sendOtp(String username) {
        Optional<User> userOpt = userRepository.findByUsername(username);
        if (userOpt.isEmpty()) {
            return ResponseEntity.status(404).body("Benutzer wurde nicht gefunden.");
        }

        User user = userOpt.get();
        String otp = otpUtil.generateOtp();
        user.setOtpCode(otp);
        user.setOtpExpiry(LocalDateTime.now().plusMinutes(15));
        user.setOtpVerified(false);
        userRepository.save(user);

        emailService.sendOtpEmail(user.getEmail(), otp);

        return ResponseEntity.ok("OTP wurde erneut per E-Mail versendet.");
    }
}
