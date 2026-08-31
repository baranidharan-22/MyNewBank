package bank.model;

public class CorporateAccount extends BankAccount {
    private static final double OVERDRAFT_LIMIT = 50000.0;

    public CorporateAccount(String accountId, double balance, Customer customer) {
        super(accountId, balance, customer);
    }

    @Override
    public synchronized void withdraw(double amount) throws InsufficientFundsException {
        if (balance - amount < -OVERDRAFT_LIMIT) {
            throw new InsufficientFundsException("Overdraft limit exceeded for corporate account.");
        }
        balance -= amount;
    }
}
