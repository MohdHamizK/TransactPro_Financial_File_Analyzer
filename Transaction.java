public class Transaction {
    private String transactionId;
    private String customerId;
    private String type; // deposit or withdrawal
    private double amount;

    public Transaction(String transactionId, String customerId, String type, double amount) {
        this.transactionId = transactionId;
        this.customerId = customerId;
        this.type = type;
        this.amount = amount;
    }
    public String getTransactionId() {
        return transactionId;
    }
    public String getCustomerId() {
        return customerId;
    }
    public String getType() {
        return type;
    }
    public double getAmount() {
        return amount;
    }
}
