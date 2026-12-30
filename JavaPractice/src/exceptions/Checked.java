class PaymentFailedExcepton extends Exception {
    private final String transactionId;

    public PaymentFailedExcepton(String message, String transactionId) {
        super(message);
        this.transactionId = transactionId;
    }

    public String getTransactionId() {
        return transactionId;
    }
}

class PaymentProcessor {
    public void processPayment(String txId, double amount) throws PaymentFailedExcepton {
        boolean networkAvailable = false;

        if(!networkAvailable) {
            throw new PaymentFailedExcepton("Gateway unreachable", txId);
        }
        System.out.println("Payment of $" + amount + " prcessed successfully");
    }
}

public class Checked {
    public static void main(String[] args) {
        PaymentProcessor processor = new PaymentProcessor();
        try {
            processor.processPayment("TXN-98765", 149.99);
        } catch (PaymentFailedExcepton e) {
            System.err.println("Error: " + e.getMessage());
            System.err.println("Failed Tx ID: " + e.getTransactionId());
        }
    }
}
