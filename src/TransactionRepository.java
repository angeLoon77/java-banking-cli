import java.util.ArrayList;
import java.util.List;

public class TransactionRepository {
    private final List<Transactions> transactions = new ArrayList<>();

    public void save(Transactions transaction){
        transactions.add(transaction);
    }

    public List<Transactions> findAccountNumber(String accountNumber){
        List<Transactions> result = new ArrayList<>();

        for (Transactions t : transactions){
            if (t.accountNumber().equals(accountNumber)){
                result.add(t);
            }
        }
        return result;
    }
}
