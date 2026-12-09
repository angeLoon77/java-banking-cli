import java.util.HashMap;
import java.util.Map;

public class AccountRepository {
    private final Map<String, Account> accounts = new HashMap<>();

    public void save(Account account) {
        accounts.put(account.getUserEmail(), account);
    }

    public Account findUserByEmail(String userEmail) {
        return accounts.get(userEmail);
    }

    public Account findAccountNumber(String accountNumber) {
        for (Account account : accounts.values()) {
            if (account.getAccountNumber().equalsIgnoreCase(accountNumber)) {
                return account;
            }
        }
        return null;
    }
}
