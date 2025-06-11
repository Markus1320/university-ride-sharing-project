package gruppeO.backend.Account;

import java.math.BigDecimal;

public class TransferRequestDTO {

    private BigDecimal amount;

    public TransferRequestDTO() {}

    public TransferRequestDTO(BigDecimal amount) {
        this.amount = amount;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }
}
