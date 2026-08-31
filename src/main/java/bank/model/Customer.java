package bank.model;
import java.util.regex.Pattern;
import java.util.regex.Matcher;

public record Customer(String name, String aadhaar) implements Comparable<Customer> {

    // Domain Concept: Validate Aadhaar for data integrity
    // Java Concept: Pattern & Matcher for regex validation
    private static final Pattern AADHAAR_PATTERN = Pattern.compile("^\\d{12}$");

    public boolean isValidAadhaar() {
        Matcher matcher = AADHAAR_PATTERN.matcher(this.aadhaar);
        return matcher.matches();
    }

    @Override
    public int compareTo(Customer other) {
        return this.name.compareTo(other.name);
    }
}

