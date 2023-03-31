package bankingSystem;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Customer {
    private String id;
    private String fullName;
    private List<Account> accounts;

    public Customer(String id, String fullName) {
        this.id = id;
        this.fullName = fullName;
        this.accounts = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public List<Account> getAccounts() {
        return accounts;
    }

    public void addAccount(Account account) {
        accounts.add(account);
    }

    public void removeAccount(Account account) {
        accounts.remove(account);
    }

    public void removeAccount(String accountId) {
        boolean removed = accounts.removeIf(account -> account.getId().equals(accountId));
        if (!removed) {
            throw new IllegalArgumentException("Account with id " + accountId + " does not exist for customer " + id);
        }
    }

    public BigDecimal getTotalBalance() {
        BigDecimal totalBalance = BigDecimal.ZERO;
        for (Account account : accounts) {
            totalBalance = totalBalance.add(account.getBalance());
        }
        return totalBalance;
    }

    public List<Account> getAccounts(String type) {
        List<Account> result = new ArrayList<>();
        for (Account account : accounts) {
            if (type.equals("checking") && account instanceof CheckingAccount) {
                result.add(account);
            } else if (type.equals("saving") && account instanceof SavingAccount) {
                result.add(account);
            }
        }
        return result;
    }
}
