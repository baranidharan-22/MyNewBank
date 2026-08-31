package bank.model;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;

public class LoanService {
    // Domain Concept: Asynchronous loan approval workflow
    // Java Concept: CompletableFuture for non-blocking operations
    public static CompletableFuture<String> asyncLoanApproval(Customer customer) {
        System.out.println("Loan approval process started for " + customer.name());

        // Step 1: Simulate CIBIL score check asynchronously
        CompletableFuture<Integer> cibilFuture = CompletableFuture.supplyAsync(() -> {
            System.out.println("Checking CIBIL score...");
            try {
                TimeUnit.SECONDS.sleep(2); // Simulate network latency
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            return 750; // Dummy CIBIL score
        });

        // Step 2: Simulate Credit check asynchronously
        CompletableFuture<Double> creditFuture = CompletableFuture.supplyAsync(() -> {
            System.out.println("Performing credit check...");
            try {
                TimeUnit.SECONDS.sleep(3); // Simulate database lookup
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            return 150000.0; // Dummy credit limit
        });

        // Step 3: Combine results and determine approval status
        return cibilFuture.thenCombine(creditFuture, (cibilScore, creditLimit) -> {
            System.out.println("CIBIL score: " + cibilScore + ", Credit limit: " + creditLimit);
            if (cibilScore > 700 && creditLimit > 100000) {
                return "Loan Approved for " + customer.name();
            } else {
                return "Loan Denied for " + customer.name();
            }
        });
    }

}
