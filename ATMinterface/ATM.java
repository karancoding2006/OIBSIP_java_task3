import java.util.Scanner;

public class ATM {
    private final Scanner scanner;

    public ATM(Scanner scanner) {
        this.scanner = scanner;
    }

    public void start(User user) {
        System.out.println("\nWelcome, " + user.getUserId() + "!");
        Account account = user.getAccount();
        boolean running = true;

        while (running) {
            printMenu();
            int choice = readValidInt();

            switch (choice) {
                case 1:
                    showHistory(account);
                    break;
                case 2:
                    withdraw(account);
                    break;
                case 3:
                    deposit(account);
                    break;
                case 4:
                    transfer(account);
                    break;
                case 5:
                    System.out.println("Thank you for using the ATM. Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option. Please choose 1-5.");
            }
        }
    }

    private void printMenu() {
        System.out.println("\n===== ATM MENU =====");
        System.out.println("1. Transaction History");
        System.out.println("2. Withdraw");
        System.out.println("3. Deposit");
        System.out.println("4. Transfer");
        System.out.println("5. Quit");
        System.out.print("Choose an option: ");
    }

    private void showHistory(Account account) {
        System.out.println("\n--- Transaction History ---");
        account.printHistory();
        System.out.printf("Current Balance: %.2f%n", account.getBalance());
    }

    private void withdraw(Account account) {
        System.out.print("Enter amount to withdraw: ");
        double amount = readValidAmount();
        if (account.withdraw(amount)) {
            System.out.printf("Withdrawal successful. New balance: %.2f%n", account.getBalance());
        }
    }

    private void deposit(Account account) {
        System.out.print("Enter amount to deposit: ");
        double amount = readValidAmount();
        account.deposit(amount);
        System.out.printf("Deposit successful. New balance: %.2f%n", account.getBalance());
    }

    private void transfer(Account account) {
        System.out.print("Enter recipient account ID: ");
        String recipient = scanner.next();
        System.out.print("Enter amount to transfer: ");
        double amount = readValidAmount();
        if (account.transfer(amount)) {
            System.out.printf("Transferred %.2f to %s. New balance: %.2f%n",
                    amount, recipient, account.getBalance());
        }
    }

    private int readValidInt() {
        while (!scanner.hasNextInt()) {
            System.out.print("Enter a valid number: ");
            scanner.next();
        }
        return scanner.nextInt();
    }

    private double readValidAmount() {
        while (true) {
            if (scanner.hasNextDouble()) {
                double val = scanner.nextDouble();
                if (val > 0) return val;
                System.out.print("Amount must be greater than zero. Try again: ");
            } else {
                System.out.print("Enter a valid positive amount: ");
                scanner.next();
            }
        }
    }
}
