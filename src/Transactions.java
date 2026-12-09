import java.math.BigDecimal;
import java.time.LocalDateTime;

public record Transactions(String accountNumber, TransactionType type, BigDecimal amount, LocalDateTime timestamp){
    public enum TransactionType{
        DEPOSIT,
        WITHDRAW,
        TRANSFER_IN,
        TRANSFER_OUT
    }
}