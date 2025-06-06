package gruppeO.backend.Account;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;


@RestController
@RequestMapping("/api/account")
public class AccountController {

    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @PostMapping("/{userId}/deposit/{amount}")
    public ResponseEntity<String> deposit(@PathVariable long userId, @PathVariable BigDecimal amount) {
        accountService.deposit(userId, amount);
        return ResponseEntity.ok("Einzahlung erfolgreich!");
    }

    @PostMapping("/transfer/{toUserId}")
    public ResponseEntity<String> transfer(@RequestBody long fromUserId, @PathVariable long toUserId, @RequestBody BigDecimal amount) {
        boolean success = accountService.transfer(fromUserId, toUserId, amount);
        if (success) {
            return ResponseEntity.ok("Transfer erfolgreich!");
        }
        return ResponseEntity.badRequest().body("Transfer nicht erfolgreich!");
    }


}
