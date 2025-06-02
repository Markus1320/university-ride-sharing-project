package gruppeO.backend.Account;

import gruppeO.backend.benutzerverwaltung.User;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.NumberFormat;
import java.util.Locale;

@Entity
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private BigDecimal balance = BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);

    @OneToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    public Account() {}

    public Account(BigDecimal balance) {
        this.balance = balance;
    }


    //Einzahlen
    public void deposit(BigDecimal amount) {
        amount = amount.setScale(2, RoundingMode.HALF_UP);
        this.balance = this.balance.add(amount);
    }


    //Geld abheben
    public boolean withdraw(BigDecimal amount) {
        amount = amount.setScale(2, RoundingMode.HALF_UP);
        if (this.balance.compareTo(amount) >= 0) {
            this.balance = this.balance.subtract(amount);
            return true;
        }
        return false;
    }




    //Getter und Setter

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public User getUser() { return user; }

    public void setUser(User user) { this.user = user; }

    public BigDecimal getBalance() {
        return balance;
    }

    public String getFormattedBalance() {
        NumberFormat formatting = NumberFormat.getCurrencyInstance(Locale.GERMANY);
        return formatting.format(balance);
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }
}
