package bank.model;
import java.util.List;
public class FraudDetectionService {
    // Domain Concept: Detect multiple high-value transactions in a short period
    // Java Concept: Labeled Break for efficient exit from nested loops
    public static void detectPattern(List<Transaction> transactions) {
        int threshold = 2; // Number of high-value transactions to flag
        double highValue = 10000;
        int fraudCount = 0;

        // Label the outer loop
        detectionLoop:
        for (int i = 0; i < transactions.size(); i++) {
            for (int j = i + 1; j < transactions.size(); j++) {
                Transaction t1 = transactions.get(i);
                Transaction t2 = transactions.get(j);

                // Check if two high-value transactions occurred back-to-back from the same account
                if (t1.getAccount().equals(t2.getAccount()) &&
                        t1.getAmount() > highValue && t2.getAmount() > highValue) {
                    fraudCount++;
                    if (fraudCount >= threshold) {
                        System.out.println("Fraud pattern detected! Exiting detection loop.");
                        break detectionLoop; // Labeled break to exit both loops
                    }
                }
            }
        }
        if (fraudCount < threshold) {
            System.out.println("No immediate fraud pattern found.");
        }
    }

}
