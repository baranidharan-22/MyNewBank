package bank.model;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class TransactionUtil {
    // Domain Concept: Generating a daily report for auditing
    // Java Concept: Try-with-resources to ensure resource closure
    public static void generateDailyReport(List<Transaction> transactions) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("daily_report.txt"))) {
            writer.write("--- Daily Transaction Report ---\n");
            for (Transaction t : transactions) {
                writer.write(t.toString() + "\n");
            }
            writer.write("--- End of Report ---");
        }
        // The writer resource is automatically closed here
    }

}
