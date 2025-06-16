package gruppeO.backend.Account;

import com.fasterxml.jackson.annotation.JsonBackReference;
import gruppeO.backend.benutzerverwaltung.User;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.math.RoundingMode;


@Entity
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private BigDecimal balance = BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);

    @OneToOne
    @JoinColumn(name = "userid", nullable = false)
    @JsonBackReference
    private User user;

    public Account() {}

    public Account(BigDecimal balance) {
        this.balance = balance;
    }


    //Einzahlen
    public void deposit(BigDecimal amount) {
        if (amount  == null) {
            throw new IllegalArgumentException("Betrag darf nicht null sein!");
        }
        amount = amount.setScale(2, RoundingMode.HALF_UP);

        if (amount.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Betrag muss größer als null sein!");
        }
        this.balance = this.balance.add(amount);
    }


    //Geld abheben
    public boolean withdraw(BigDecimal amount) {
        if (amount == null) {
            throw new IllegalArgumentException("Betrag darf nicht null sein!");
        }
        amount = amount.setScale(2, RoundingMode.HALF_UP);
        if (amount.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Betrag muss größer als null sein!");
        }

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

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }
}
