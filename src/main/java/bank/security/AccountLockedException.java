package bank.security;

public class AccountLockedException extends Exception {

    public AccountLockedException(String message) {
        super(message);
    }
}