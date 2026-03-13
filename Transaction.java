import java.time.LocalDateTime;

public class Transaction {

    private final String type;
    private final double amount;
    private final LocalDateTime dateTime;

    public Transaction(String type, double amount) {
        this.type = type;
        this.amount = amount;
        this.dateTime = LocalDateTime.now();
    }

    public String getType() {
        return type;
    }

    public double getAmount() {
        return amount;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    @Override
    public String toString() {
        return type + " : " + amount + " at " + dateTime;
    }
}