package gruppeO.backend.Account;

import java.math.BigDecimal;

public class DepositRequestDTO {

    private BigDecimal amount;

    public DepositRequestDTO() {}

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }
}
