package bank.security;

public class AccountSecurity {
    private final AccountPinChecker pinChecker;
    private static final int MAX_ATTEMPTS = 3;

    public AccountSecurity() {
        this.pinChecker = new AccountPinChecker();
    }

    public void enterPin(String pin) throws AccountLockedException {
        // Domain Concept: Meenakshi logs failed attempts
        // Java Concept: Inner class for on-the-fly logging
        class PinAttemptLogger {
            void logAttempt(boolean success) {
                System.out.println("PIN attempt logged. Success: " + success + ". Attempts remaining: " + (MAX_ATTEMPTS - pinChecker.failedAttempts));
            }
        }
        PinAttemptLogger logger = new PinAttemptLogger();

        if (pinChecker.isLocked()) {
            throw new AccountLockedException("Account is locked due to too many failed attempts.");
        }

        if (!pinChecker.checkPin(pin)) {
            logger.logAttempt(false);
            if (pinChecker.isLocked()) {
                throw new AccountLockedException("Account locked. Please contact your branch manager.");
            }
        } else {
            logger.logAttempt(true);
            System.out.println("PIN correct. Access granted.");
            pinChecker.resetAttempts();
        }
    }

    // Domain Concept: Encapsulate PIN logic securely
    // Java Concept: Nested Static Class to group related security logic
    private static class AccountPinChecker {
        private String correctPin = "9876"; // Dummy PIN
        private int failedAttempts = 0;

        boolean checkPin(String pin) {
            if (!pin.equals(correctPin)) {
                failedAttempts++;
                return false;
            }
            return true;
        }

        boolean isLocked() {
            return failedAttempts >= MAX_ATTEMPTS;
        }

        void resetAttempts() {
            failedAttempts = 0;
        }
    }

}
