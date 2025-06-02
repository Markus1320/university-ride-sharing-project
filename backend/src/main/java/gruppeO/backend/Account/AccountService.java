package gruppeO.backend.Account;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
public class AccountService {

    private final AccountRepository accountRepository;

    public AccountService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    //Account erstellen
    public Account createAccount(Account account) {
        return accountRepository.save(account);
    }


    //Geld einzahlen
    @Transactional
    public void deposit (Long userId, BigDecimal amount) {
        Account account = accountRepository.findByUserId(userId).orElseThrow(() -> new IllegalArgumentException("Account not found"));
        account.deposit(amount);
        accountRepository.save(account);
    }

    //Geld überweisen
    @Transactional
    public boolean transfer(Long fromUserId, Long toUserId, BigDecimal amount) {
        Account from = accountRepository.findByUserId(fromUserId).orElseThrow(() -> new IllegalArgumentException("From-Account not found"));

        Account to = accountRepository.findByUserId(toUserId).orElseThrow(() -> new IllegalArgumentException("To-Account not found"));

        if (!from.withdraw(amount)) {
            return false;
        }

        to.deposit(amount);

        accountRepository.save(from);
        accountRepository.save(to);

        return true;

    }



}
