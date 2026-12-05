import java.time.format.DateTimeFormatter;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

public class Main {
    void main(String[] args) {
        UserRepository userRepository = new UserRepository();
        AccountRepository accountRepository = new AccountRepository();
        TransactionRepository transactionRepository = new TransactionRepository();

        AuthService authService = new AuthService(userRepository, accountRepository);
        PaymentService paymentService = new PaymentService(accountRepository, transactionRepository);

        User loggedUser = null;
        boolean running = true;

        while (running) {
            if (loggedUser == null) {
                IO.println("\n1 - Create Account | 2 - Login | 0 - Exit");
                String option = IO.readln();

                switch (option) {
                    case "1" -> {
                        String email = IO.readln("Email: ");
                        String password = IO.readln("Password: ");

                        if (authService.register(email, password)) {
                            IO.println("Account Created!");
                        } else {
                            IO.println("ERROR: Email has already been used!");
                        }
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
            } else {
                IO.println("\n1 - Deposit | 2 - Withdraw | 3 - Balance | 4 - Statement | 0 - Logout");
                String option = IO.readln();

                switch (option) {
                    case "1" -> {
                        BigDecimal amount = new BigDecimal(IO.readln("Insert Amount: "));
                        if (paymentService.deposit(loggedUser.userEmail(), amount)) {
                            IO.println("Your new balance is: " + "$" + paymentService.getBalance(loggedUser.userEmail()));
                        } else {
                            IO.println("Invalid amount.");
                        }
                    }
                    case "2" -> {
                        BigDecimal amount = new BigDecimal(IO.readln("Insert the amount you'd like to withdraw: "));
                        if (paymentService.withdraw(loggedUser.userEmail(), amount)) {
                            IO.println("Your new balance is: " + "$ " + paymentService.getBalance(loggedUser.userEmail()));
                        } else {
                            IO.println("Insufficient funds or invalid amount.");
                        }
                    }
                    case "3" -> IO.println("Your balance is: " + "$" + paymentService.getBalance(loggedUser.userEmail()));
                    case "4" -> {
                        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
                        List<Transactions> statement = paymentService.getStatement(loggedUser.userEmail());
                        for (Transactions tx : statement) {
                            IO.println("[%s] %-8s | $ %s".formatted(tx.timestamp().format(fmt),
                                    tx.type(),
                                    tx.amount()
                            ));
                        }
                    }
                    case "0" -> loggedUser = null;
                    default -> IO.println("Invalid option.");
                }
            }
        }
    }
}