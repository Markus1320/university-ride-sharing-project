package gruppeO.backend.Account;

import java.math.BigDecimal;

public class AccountDTO {

    private Long id;
    private BigDecimal balanceDTO;

    public AccountDTO() {}

    public AccountDTO(Account account) {
        this.id = account.getId();
        this.balanceDTO = account.getBalance();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public BigDecimal getBalanceDTO() {
        return balanceDTO;
    }

    public void setBalanceDTO(BigDecimal balanceDTO) {
        this.balanceDTO = balanceDTO;
    }
}
