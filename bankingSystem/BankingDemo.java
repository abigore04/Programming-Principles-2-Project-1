package bankingSystem;

import java.math.BigDecimal;

public class BankingDemo {
    public static void main(String[] args) {
        // create a banking system
        Banking banking = new Banking();

        // create a customer
        Customer customer = new Customer("17954", "Farid Ibadov");
        banking.addCustomer(customer);

        // create a checking account for the customer
        CheckingAccount checkingAccount = banking.createCheckingAccount(customer, new BigDecimal("1000"), new BigDecimal("500"));
        System.out.println("Created checking account: " + checkingAccount.getId());

        // create a saving account for the customer
        SavingAccount savingAccount = banking.createSavingAccount(customer, new BigDecimal("5000"), new BigDecimal("0.02"));
        System.out.println("Created saving account: " + savingAccount.getId());

        // deposit money into the checking account
        checkingAccount.deposit(new BigDecimal("500"));
        System.out.println("Deposited $500 into checking account. New balance: " + checkingAccount.getBalance());

        // withdraw money from the checking account
        checkingAccount.withdraw(new BigDecimal("700"));
        System.out.println("Withdrew $700 from checking account. New balance: " + checkingAccount.getBalance());

        // try to withdraw more money than the available balance and overdraft limit from the checking account
        try {
            checkingAccount.withdraw(new BigDecimal("2000"));
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        // add interest to the saving account
        savingAccount.addInterest();
        System.out.println("Added interest to saving account. New balance: " + savingAccount.getBalance());

        // remove the saving account from the customer
        customer.removeAccount(savingAccount);
        System.out.println("Removed saving account: " + savingAccount.getId());

        // remove the customer from the banking system
        banking.removeCustomer(customer);
        System.out.println("Removed customer: " + customer.getId());
    }
}
