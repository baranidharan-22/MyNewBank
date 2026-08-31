package bank.model;

public class SavingsAccount extends BankAccount {

    public SavingsAccount(String accountId, double balance, Customer customer) {
        super(accountId, balance, customer);
    }

    @Override
    public synchronized void withdraw(double amount) throws InsufficientFundsException {
        if (amount > balance) {
            throw new InsufficientFundsException("Not enough balance in savings account.");
        }
        balance -= amount;
    }
}
