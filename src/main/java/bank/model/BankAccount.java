package bank.model;

public abstract class BankAccount {

    private final String accountId;
    protected double balance;
    private final Customer customer;

    public BankAccount(String accountId, double balance, Customer customer) {
        this.accountId = accountId;
        this.balance = balance;
        this.customer = customer;
    }

    public String getAccountId() {
        return accountId;
    }

    public double getBalance() {
        return balance;
    }

    public Customer getCustomer() {
        return customer;
    }

    public synchronized void deposit(double amount) {
        if (amount > 0) {
            this.balance += amount;
        }
    }

    public abstract void withdraw(double amount) throws InsufficientFundsException;
}