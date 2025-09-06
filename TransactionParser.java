import java.util.*;

public class TransactionParser {
    // Parse a single csv line into a Transaction
    public static Transaction parseLine(String line) {
        String[] split = line.trim().split(",");
        if (split.length != 4) throw new IllegalArgumentException("Malformed line: " + line);
        String transactionId = split[0];
        String customerId = split[1];
        String type = split[2];
        double amount = Double.parseDouble(split[3]);
        return new Transaction(transactionId, customerId, type, amount);
    }
}
