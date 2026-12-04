import java.math.BigDecimal;

public class Account {
    private final String accountNumber;
    private final String userEmail;
    private BigDecimal balance;

    public Account(String accountNumber, String userEmail) {
        this.accountNumber = accountNumber;
        this.userEmail = userEmail;
        this.balance = BigDecimal.ZERO;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void deposit(BigDecimal amount) {
        this.balance = this.balance.add(amount);
    }

    public void withdraw(BigDecimal amount) {
        this.balance = this.balance.subtract(amount);
    }
}
