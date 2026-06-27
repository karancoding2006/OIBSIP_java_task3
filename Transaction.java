public class Transaction {
    private final String type;
    private final double amount;
    private final double balanceAfter;

    public Transaction(String type, double amount, double balanceAfter) {
        this.type = type;
        this.amount = amount;
        this.balanceAfter = balanceAfter;
    }

    @Override
    public String toString() {
        return String.format("%-10s | Amount: %8.2f | Balance: %10.2f", type, amount, balanceAfter);
    }
}
