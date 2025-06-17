package gruppeO.backend;

import gruppeO.backend.Account.Account;
import gruppeO.backend.Account.AccountRepository;
import gruppeO.backend.Account.AccountService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class AccountTest {

    private AccountRepository accountRepository;
    private AccountService accountService;

    @BeforeEach
    void setUp() {
        accountRepository = mock(AccountRepository.class);
        accountService = new AccountService(accountRepository);
    }

    @Test
    void testDeposit_Success() {
        Account account = new Account(BigDecimal.valueOf(100));
        when(accountRepository.findByUserId(1L)).thenReturn(Optional.of(account));

        accountService.deposit(1L, BigDecimal.valueOf(50));

        assertEquals(BigDecimal.valueOf(150.00).setScale(2), account.getBalance());
        verify(accountRepository).save(account);
    }

    @Test
    void testDeposit_AccountNotFound() {
        when(accountRepository.findByUserId(99L)).thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class, () -> {
            accountService.deposit(99L, BigDecimal.valueOf(50));
        });
    }

    @Test
    void testTransfer_Success() {
        Account from = new Account(BigDecimal.valueOf(200));
        Account to = new Account(BigDecimal.valueOf(100));

        when(accountRepository.findByUserId(1L)).thenReturn(Optional.of(from));
        when(accountRepository.findByUserId(2L)).thenReturn(Optional.of(to));

        boolean result = accountService.transfer(1L, 2L, BigDecimal.valueOf(50));

        assertTrue(result);
        assertEquals(BigDecimal.valueOf(150.00).setScale(2), from.getBalance());
        assertEquals(BigDecimal.valueOf(150.00).setScale(2), to.getBalance());

        verify(accountRepository).save(from);
        verify(accountRepository).save(to);
    }

    @Test
    void testTransfer_InsufficientFunds() {
        Account from = new Account(BigDecimal.valueOf(30));
        Account to = new Account(BigDecimal.valueOf(100));

        when(accountRepository.findByUserId(1L)).thenReturn(Optional.of(from));
        when(accountRepository.findByUserId(2L)).thenReturn(Optional.of(to));

        boolean result = accountService.transfer(1L, 2L, BigDecimal.valueOf(50));

        assertFalse(result);
        assertEquals(0, from.getBalance().compareTo(BigDecimal.valueOf(30.00).setScale(2)));
        assertEquals(0, to.getBalance().compareTo(BigDecimal.valueOf(100.00).setScale(2)));

        verify(accountRepository, never()).save(to);
    }

    @Test
    void testTransfer_AccountNotFound() {
        when(accountRepository.findByUserId(1L)).thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class, () -> {
            accountService.transfer(1L, 2L, BigDecimal.valueOf(50));
        });
    }
}
