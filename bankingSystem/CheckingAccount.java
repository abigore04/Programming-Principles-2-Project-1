package bankingSystem;

import java.math.BigDecimal;

public class CheckingAccount extends Account {
    private BigDecimal overDraftLimit;

    public CheckingAccount(String id, BigDecimal overDraftLimit) {
        super(id);
        this.overDraftLimit = overDraftLimit;
    }

    public BigDecimal getOverDraftLimit() {
        return overDraftLimit;
    }

    @Override
    public void withdraw(BigDecimal amount) {
        BigDecimal limit = overDraftLimit.negate();
        BigDecimal availableBalance = getBalance().add(limit);
        if (amount.compareTo(availableBalance) <= 0) {
            setBalance(getBalance().subtract(amount));
        } else {
            throw new IllegalArgumentException("Withdrawal amount exceeds available balance and overdraft limit");
        }
    }

    private void setBalance(BigDecimal newBalance) {
        super.balance = newBalance;
    }
}
