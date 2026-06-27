public class User {
    private final String userId;
    private final String pin;
    private final Account account;

    public User(String userId, String pin, double initialBalance) {
        this.userId = userId;
        this.pin = pin;
        this.account = new Account(initialBalance);
    }

    public boolean authenticate(String inputId, String inputPin) {
        return this.userId.equals(inputId) && this.pin.equals(inputPin);
    }

    public String getUserId() {
        return userId;
    }

    public Account getAccount() {
        return account;
    }
}
