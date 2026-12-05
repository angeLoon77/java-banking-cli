import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public class PaymentService {
    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;

    public PaymentService(AccountRepository accountRepository, TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
        this.accountRepository = accountRepository;
    }

    public boolean deposit(String userEmail, BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            return false;
        }

        Account account = accountRepository.findUserByEmail(userEmail);
        if (account == null) {
            return false;
        }

        account.deposit(amount);

        Transactions tx = new Transactions(
                account.getAccountNumber(),
                Transactions.TransactionType.DEPOSIT,
                amount,
                LocalDateTime.now()
        );
        transactionRepository.save(tx);

        return true;
    }

    public boolean withdraw(String userEmail, BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            return false;
        }
        Account account = accountRepository.findUserByEmail(userEmail);

        if (account == null || account.getBalance().compareTo(amount) < 0) {
            return false;
        }

        account.withdraw(amount);

        Transactions tx = new Transactions(
                account.getAccountNumber(),
                Transactions.TransactionType.WITHDRAW,
                amount,
                LocalDateTime.now()
        );
        transactionRepository.save(tx);

        return true;
    }

    public BigDecimal getBalance(String userEmail) {
        Account account = accountRepository.findUserByEmail(userEmail);

        if (account == null) {
            return BigDecimal.ZERO;
        }
        return account.getBalance();
    }

    public List<Transactions> getStatement(String userEmail) {
        Account account = accountRepository.findUserByEmail(userEmail);

        if (account == null) {
            return List.of();
        }
        return transactionRepository.findAccountNumber(account.getAccountNumber());
    }
}
