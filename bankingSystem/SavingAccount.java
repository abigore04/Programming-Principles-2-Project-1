package bankingSystem;

import java.math.BigDecimal;

public class SavingAccount extends Account {
    private BigDecimal interestRate;

    public SavingAccount(String id, BigDecimal interestRate) {
        super(id);
        this.interestRate = interestRate;
    }

    public BigDecimal getInterestRate() {
        return interestRate;
    }

    @Override
    public void withdraw(BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be greater than zero");
        }
        if (amount.compareTo(getBalance()) <= 0) {
            setBalance(getBalance().subtract(amount));
        } else {
            throw new IllegalArgumentException("Withdrawal amount exceeds available balance");
        }
    }

    public void addInterest() {
        BigDecimal interest = getBalance().multiply(interestRate);
        deposit(interest);
    }

    private void setBalance(BigDecimal newBalance) {
        super.balance = newBalance;
    }
}
