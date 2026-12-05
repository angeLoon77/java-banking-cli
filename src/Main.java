import java.util.List;
import java.math.BigDecimal;

public class Main {
    void main(String[] args) {
        UserRepository userRepository = new UserRepository();
        AccountRepository accountRepository = new AccountRepository();
        TransactionRepository transactionRepository = new TransactionRepository();

        AuthService authService = new AuthService(userRepository, accountRepository);
        PaymentService paymentService = new PaymentService(accountRepository, transactionRepository);

        User loggedUser = null;

        while (true) {
            if (loggedUser == null) {
                IO.println("\n1 - Create Account | 2 - Login | 0 - Exit");
                String option = IO.readln();

                if (option.equals("1")) {
                    String email = IO.readln("Email: ");
                    String password = IO.readln("password: ");

                    if (authService.register(email, password)) {
                        IO.println("Account Created!");
                    } else {
                        IO.println("ERROR: Email has already been used!");
                    }
                } else if (option.equals("2")) {
                    IO.println("Insert your Credentials!");
                    String email = IO.readln("Email: ");
                    String password = IO.readln("password: ");


                    loggedUser = authService.login(email, password);

                    if (loggedUser != null) {
                        IO.println("Welcome to the Bank!");
                    } else {
                        IO.println("Incorrect Credentials!");
                    }
                } else if (option.equals("0")) {
                    break;
                }
            } else {
                IO.println("\n1 - Deposit | 2 - Withdraw | 3 - Balance | 4 - Statement | 0 - Logout");

                String option = IO.readln();

                if (option.equals("1")) {
                    BigDecimal amount = new BigDecimal(IO.readln("Insert Amount: "));
                    paymentService.deposit(loggedUser.userEmail(), amount);
                    IO.println("Your new balance is: " + paymentService.getBalance(loggedUser.userEmail()));
                } else if (option.equals("2")) {
                    BigDecimal amount = new BigDecimal(IO.readln("Insert the amount you'd like to withdraw: "));
                    if (paymentService.withdraw(loggedUser.userEmail(), amount)) {
                        IO.println("Your new balance is: " + paymentService.getBalance(loggedUser.userEmail()));
                    } else {
                        IO.println("Insufficient funds or Invalid amount");
                    }

                } else if (option.equals("3")) {
                    IO.println("Your balance is: " + paymentService.getBalance(loggedUser.userEmail()));
                } else if (option.equals("4")) {
                    List<Transactions> statement = paymentService.getStatement(loggedUser.userEmail());
                    for (Transactions tx : statement) {
                        IO.println(tx);
                    }
                } else if (option.equals("0")) {
                    loggedUser = null;
                }
            }

        }

    }
}




