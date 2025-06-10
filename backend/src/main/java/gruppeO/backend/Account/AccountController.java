package gruppeO.backend.Account;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.security.Principal;


@RestController
@RequestMapping("/api/account")
public class AccountController {

    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @PostMapping("/{userId}/deposit/{amount}")
    public ResponseEntity<String> deposit(Principal principal, @PathVariable long userId, @PathVariable BigDecimal amount) {
        if(principal == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        accountService.deposit(userId, amount);
        return ResponseEntity.ok("Einzahlung erfolgreich!");
    }

    @PostMapping("/transfer/{toUserId}")
    public ResponseEntity<String> transfer(Principal principal, @RequestBody long fromUserId, @PathVariable long toUserId, @RequestBody BigDecimal amount) {
        if (principal == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }

        boolean success = accountService.transfer(fromUserId, toUserId, amount);
        if (success) {
            return ResponseEntity.ok("Transfer erfolgreich!");
        }
        return ResponseEntity.badRequest().body("Transfer nicht erfolgreich!");
    }


}
