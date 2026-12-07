import java.math.BigDecimal;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class Main {
    private User loggedUser = null;
    private boolean running = true;

    void main(String[] args) {
        UserRepository userRepository = new UserRepository();
        AccountRepository accountRepository = new AccountRepository();
        TransactionRepository transactionRepository = new TransactionRepository();

        AuthService authService = new AuthService(userRepository, accountRepository);
        PaymentService paymentService = new PaymentService(accountRepository, transactionRepository);

        while (running) {
            if (loggedUser == null) {
                handleAuthMenu(authService);
            } else {
                handleBankMenu(paymentService);
            }
        }
    }

    private void handleAuthMenu(AuthService authService) {
        IO.println("\n1 - Create Account | 2 - Login | 0 - Exit");
        String option = IO.readln();
        try {
            switch (option) {
                case "1" -> {
                    String email = IO.readln("Email: ");
                    String password = IO.readln("Password: ");

                    authService.register(email, password);
                    IO.println("Account Created");
                }
                case "2" -> {
                    IO.println("Insert your Credentials!");
                    String email = IO.readln("Email: ");
                    String password = IO.readln("Password: ");

                    loggedUser = authService.login(email, password);

                    if (loggedUser != null) {
                        IO.println("Welcome to the Bank!");
                    } else {
                        IO.println("Incorrect Credentials!");
                    }
                }
                case "0" -> running = false;
                default -> IO.println("Invalid option.");
            }
        } catch (Exceptions.EmailAlreadyExists e) {
            IO.println("ERROR: " + e.getMessage());
        }
    }

    private void handleBankMenu(PaymentService paymentService) {
        IO.println("\n1 - Deposit | 2 - Withdraw | 3 - Balance | 4 - Statement | 0 - Logout");
        String option = IO.readln();
        try {
            switch (option) {
                case "1" -> {
                    BigDecimal amount = new BigDecimal(IO.readln("Insert Amount: "));
                    paymentService.deposit(loggedUser.userEmail(), amount);
                    IO.println("Your new balance is: " + paymentService.getBalance(loggedUser.userEmail()));
                }
                case "2" -> {
                    BigDecimal amount = new BigDecimal(IO.readln("Insert the amount you'd like to withdraw: "));
                    paymentService.withdraw(loggedUser.userEmail(), amount);
                    IO.println("Your new balance is: " + paymentService.getBalance(loggedUser.userEmail()));
                }
                case "3" -> IO.println("Your balance is: " + paymentService.getBalance(loggedUser.userEmail()));
                case "4" -> {
                    DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
                    List<Transactions> statement = paymentService.getStatement(loggedUser.userEmail());

                    for (Transactions tx : statement) {
                        IO.println("[%s] %-8s | $ %s".formatted(
                                tx.timestamp().format(fmt),
                                tx.type(),
                                tx.amount()
                        ));
                    }
                }
                case "0" -> loggedUser = null;
                default -> IO.println("Invalid option.");
            }
        } catch (NumberFormatException _) {
            IO.println("ERROR: Invalid number format");
        } catch (Exceptions.InvalidAmount | Exceptions.InsufficientFunds | Exceptions.AccountNotFound e) {
            IO.println("ERROR: " + e.getMessage());
        }
    }
}
