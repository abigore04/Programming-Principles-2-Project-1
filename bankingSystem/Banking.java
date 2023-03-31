package bankingSystem;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Banking {
    private List<Customer> customers;

    public Banking() {
        this.customers = new ArrayList<>();
    }

    public void addCustomer(Customer customer) {
        customers.add(customer);
    }

    public void removeCustomer(Customer customer) {
        customers.remove(customer);
    }

    public void removeCustomer(String customerId) {
        customers.removeIf(c -> c.getId().equals(customerId));
    }

    public List<Customer> getCustomers() {
        return customers;
    }

    public Customer getCustomer(String customerId) {
        for (Customer customer : customers) {
            if (customer.getId().equals(customerId)) {
                return customer;
            }
        }
        return null;
    }

    public CheckingAccount createCheckingAccount(Customer customer, BigDecimal balance, BigDecimal overDraftLimit) {
        CheckingAccount account = new CheckingAccount(customer.getId() + "-C-" + (customer.getAccounts().size() + 1), overDraftLimit);
        account.deposit(balance);
        customer.addAccount(account);
        return account;
    }

    public SavingAccount createSavingAccount(Customer customer, BigDecimal balance, BigDecimal interestRate) {
        SavingAccount account = new SavingAccount(customer.getId() + "-S-" + (customer.getAccounts().size() + 1), interestRate);
        account.deposit(balance);
        customer.addAccount(account);
        return account;
    }
}
