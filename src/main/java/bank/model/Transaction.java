package bank.model;

public class Transaction {
    private final String txnId;
    private final double amount;
    private final boolean fraud;
    private final BankAccount account;

    public Transaction(String txnId, double amount, boolean fraud, BankAccount account) {
        this.txnId = txnId;
        this.amount = amount;
        this.fraud = fraud;
        this.account = account;
    }

    public boolean isFraud() {
        return fraud;
    }

    public BankAccount getAccount() {
        return account;
    }

    public String getTxnId() {
        return txnId;
    }

    // Fix: Added the missing getAmount() method
    public double getAmount() {
        return amount;
    }

    @Override
    public String toString() {
        return "Txn: " + txnId + " | Amt: " + amount + " | Fraud? " + fraud + " | Account: " + account.getAccountId();
    }

}
