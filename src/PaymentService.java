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

    public void deposit(String userEmail, BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new Exceptions.InvalidAmount("The Deposit amount must be greater than 0");
        }

        Account account = accountRepository.findUserByEmail(userEmail);
        if (account == null) {
            throw new Exceptions.AccountNotFound("Account not found");
        }

        account.deposit(amount);

        Transactions tx = new Transactions(
                account.getAccountNumber(),
                Transactions.TransactionType.DEPOSIT,
                amount,
                LocalDateTime.now()
        );
        transactionRepository.save(tx);

    }

    public void withdraw(String userEmail, BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new Exceptions.InvalidAmount("Withdrawal amount must be greater than 0");
        }
        Account account = accountRepository.findUserByEmail(userEmail);
        if (account == null) {
            throw new Exceptions.AccountNotFound("Account not found");
        }

        if (account.getBalance().compareTo(amount) < 0){
            throw new Exceptions.InsufficientFunds("Insufficient funds");
        }
        account.withdraw(amount);

        Transactions tx = new Transactions(
                account.getAccountNumber(),
                Transactions.TransactionType.WITHDRAW,
                amount,
                LocalDateTime.now()
        );
        transactionRepository.save(tx);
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
