import java.util.Scanner;

public class ATMMain {

    // Demo user: ID = "user123", PIN = "1234", Balance = 10000.00
    private static final User DEMO_USER = new User("user123", "1234", 10000.00);
    private static final int MAX_LOGIN_ATTEMPTS = 3;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("============================");
        System.out.println("       WELCOME TO ATM       ");
        System.out.println("============================");

        User loggedInUser = login(scanner);

        if (loggedInUser != null) {
            ATM atm = new ATM(scanner);
            atm.start(loggedInUser);
        } else {
            System.out.println("Too many failed attempts. Card blocked. Please contact your bank.");
        }

        scanner.close();
    }

    private static User login(Scanner scanner) {
        for (int attempt = 1; attempt <= MAX_LOGIN_ATTEMPTS; attempt++) {
            System.out.print("\nEnter User ID: ");
            String userId = scanner.next();
            System.out.print("Enter PIN: ");
            String pin = scanner.next();

            if (DEMO_USER.authenticate(userId, pin)) {
                System.out.println("Login successful.");
                return DEMO_USER;
            } else {
                int remaining = MAX_LOGIN_ATTEMPTS - attempt;
                if (remaining > 0) {
                    System.out.println("Invalid credentials. " + remaining + " attempt(s) remaining.");
                }
            }
        }
        return null;
    }
}
