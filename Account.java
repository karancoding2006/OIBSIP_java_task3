import java.util.ArrayList;
import java.util.List;

public class Account {
    private double balance;
    private final List<Transaction> transactions;

    public Account(double initialBalance) {
        this.balance = initialBalance;
        this.transactions = new ArrayList<>();
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        balance += amount;
        transactions.add(new Transaction("DEPOSIT", amount, balance));
    }

    public boolean withdraw(double amount) {
        if (amount > balance) {
            System.out.println("Insufficient balance.");
            return false;
        }
        balance -= amount;
        transactions.add(new Transaction("WITHDRAW", amount, balance));
        return true;
    }

    public boolean transfer(double amount) {
        if (amount > balance) {
            System.out.println("Insufficient balance.");
            return false;
        }
        balance -= amount;
        transactions.add(new Transaction("TRANSFER", amount, balance));
        return true;
    }

    public void printHistory() {
        if (transactions.isEmpty()) {
            System.out.println("No transactions yet.");
            return;
        }
        System.out.println(String.format("%-10s | %-18s | %-20s", "Type", "Amount", "Balance After"));
        System.out.println("-".repeat(54));
        for (Transaction t : transactions) {
            System.out.println(t);
        }
    }
}
