import java.io.*;
import java.util.*;
import java.util.concurrent.*;

public class ConcurrentTransactionProcessor {
    public static void main(String[] args) throws Exception {
        if (args.length == 0) {
            System.out.println("Usage: java ConcurrentTransactionProcessor <file1.csv> <file2.csv> ...");
            return;
        }

        ExecutorService executor = Executors.newFixedThreadPool(args.length);
        List<Future<List<Transaction>>> futures = new ArrayList<>();
        for (String file : args) {
            futures.add(executor.submit(() -> readTransactionsFromFile(file)));
        }

        List<Transaction> allTransactions = new ArrayList<>();
        for (int i = 0; i < args.length; i++) {
            try {
                allTransactions.addAll(futures.get(i).get());
            } catch (Exception e) {
                System.out.println("Error processing file: " + args[i] + " - " + e.getMessage());
            }
        }
        executor.shutdown();

        printAnalytics(allTransactions);
    }

    private static List<Transaction> readTransactionsFromFile(String filename) {
        List<Transaction> transactions = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            boolean firstLine = true;
            int lineNum = 0;
            while ((line = reader.readLine()) != null) {
                lineNum++;
                if (firstLine && line.toLowerCase().contains("transactionid")) { // skip header
                    firstLine = false;
                    continue;
                }
                try {
                    Transaction t = TransactionParser.parseLine(line);
                    transactions.add(t);
                } catch (IllegalArgumentException ex) {
                    System.out.println("Warning: skipped malformed line in " + filename + " (line " + lineNum + "): " + line);
                }
            }
        } catch (FileNotFoundException fnf) {
            System.out.println("File not found: " + filename);
        } catch (Exception e) {
            System.out.println("Error reading file " + filename + ": " + e.getMessage());
        }
        return transactions;
    }

    private static void printAnalytics(List<Transaction> transactions) {
        // 1. Total number of deposits
        long numDeposits = transactions.stream()
                .filter(t -> t.getType().equalsIgnoreCase("deposit"))
                .count();
        // 2. Total sum of deposit amounts
        double sumDeposits = transactions.stream()
                .filter(t -> t.getType().equalsIgnoreCase("deposit"))
                .mapToDouble(Transaction::getAmount)
                .sum();
        // 3. Map of total transaction value per customer
        Map<String, Double> totalPerCustomer = new HashMap<>();
        // More analytics: withdrawals and net balances
        long numWithdrawals = transactions.stream()
                .filter(t -> t.getType().equalsIgnoreCase("withdrawal"))
                .count();
        double sumWithdrawals = transactions.stream()
                .filter(t -> t.getType().equalsIgnoreCase("withdrawal"))
                .mapToDouble(Transaction::getAmount)
                .sum();
        Map<String, Double> netBalances = new HashMap<>();

        for (Transaction t : transactions) {
            totalPerCustomer.put(t.getCustomerId(),
                    totalPerCustomer.getOrDefault(t.getCustomerId(), 0.0) + t.getAmount());
            double amt = (t.getType().equalsIgnoreCase("deposit")) ? t.getAmount() : -t.getAmount();
            netBalances.put(t.getCustomerId(), netBalances.getOrDefault(t.getCustomerId(), 0.0) + amt);
        }
        // 4. Highest single transaction
        Transaction maxTx = transactions.stream()
                .max(Comparator.comparingDouble(Transaction::getAmount))
                .orElse(null);
        // Print
        System.out.println("----- Banking Backoffice Summary -----");
        System.out.println("Total number of deposits: " + numDeposits);
        System.out.println("Total sum of deposit amounts: $" + String.format("%.2f",sumDeposits));
        System.out.println("Total number of withdrawals: " + numWithdrawals);
        System.out.println("Total sum of withdrawal amounts: $" + String.format("%.2f",sumWithdrawals));
        System.out.println("\nTotal transaction value per customer:");
        for (Map.Entry<String, Double> entry : totalPerCustomer.entrySet()) {
            System.out.println("  Customer " + entry.getKey() + ": $" + String.format("%.2f", entry.getValue()));
        }
        System.out.println("\nNet balance per customer:");
        for (Map.Entry<String, Double> entry : netBalances.entrySet()) {
            System.out.println("  Customer " + entry.getKey() + ": $" + String.format("%.2f", entry.getValue()));
        }
        if (maxTx != null) {
            System.out.println("\nTransaction with highest amount:");
            System.out.println("  ID: " + maxTx.getTransactionId() + ", Customer: " + maxTx.getCustomerId() + ", Type: " + maxTx.getType() + ", Amount: $" + String.format("%.2f", maxTx.getAmount()));
        }
        System.out.println("--------------------------------------");
    }
}
