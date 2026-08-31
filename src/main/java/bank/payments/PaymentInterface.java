package bank.payments;
import bank.model.BankAccount;
import bank.model.InsufficientFundsException;

public interface PaymentInterface {
    default void transferFunds(BankAccount from, BankAccount to, double amount, TxType type) {
        // Domain Concept: Different transaction fees based on type
        // Java Concept: Switch expression (Java 14+) for clean logic
        double fee = switch (type) {
            case NEFT -> 5.00;
            case RTGS -> 25.00;
            case IMPS -> 10.00;
            case UPI -> 0.00;
        };

        try {
            from.withdraw(amount + fee);
            to.deposit(amount);
            System.out.println("Transferred " + amount + " using " + type + " with a fee of " + fee);
        } catch (InsufficientFundsException e) {
            System.out.println("Transfer failed: " + e.getMessage());
        }
    }

}
