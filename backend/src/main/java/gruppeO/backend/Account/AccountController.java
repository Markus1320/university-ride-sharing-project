package gruppeO.backend.Account;

import gruppeO.backend.benutzerverwaltung.User;
import gruppeO.backend.benutzerverwaltung.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.security.Principal;
import java.util.Optional;


@RestController
@RequestMapping("/api/account")
public class AccountController {

    private final AccountService accountService;
    private final UserService userService;

    public AccountController(AccountService accountService, UserService userService) {
        this.accountService = accountService;
        this.userService = userService;
    }

    @PostMapping("/{userId}/deposit")
    public ResponseEntity<String> deposit(Principal principal, @PathVariable long userId, @RequestBody DepositRequestDTO depositRequestDTO) {
        if(principal == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Nicht Authentifiziert!");
        }

        Optional<User> currentUser = userService.getUserByUsername(principal.getName());
        if (currentUser.isEmpty()) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Benutzer nicht gefunden!");
        }

        if (!currentUser.get().getId().equals(userId)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Sie dürfen nur auf Ihr eigenes Konto einzahlen!");
        }

        if (depositRequestDTO.getAmount() == null || depositRequestDTO.getAmount().compareTo(BigDecimal.ZERO) < 0) {
            return ResponseEntity.badRequest().body("Ungültiger Geldbetrag!");
        }
        accountService.deposit(userId, depositRequestDTO.getAmount());
        return ResponseEntity.ok("Einzahlung erfolgreich!");
    }

    @PostMapping("/transfer/{toUserId}")
    public ResponseEntity<String> transfer(Principal principal,
                                           @PathVariable long toUserId,
                                           @RequestBody TransferRequestDTO transferRequestDTO) {
        if (principal == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Nicht Authentifiziert!");
        }

        Optional<User> currentUser = userService.getUserByUsername(principal.getName());

        if (currentUser.isEmpty()) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Benutzer nicht gefunden!");
        }

        boolean success = accountService.transfer(currentUser.get().getId(), toUserId, transferRequestDTO.getAmount());
        if (success) {
            return ResponseEntity.ok("Transfer erfolgreich!");
        }
        return ResponseEntity.badRequest().body("Transfer nicht erfolgreich!");
    }


}
