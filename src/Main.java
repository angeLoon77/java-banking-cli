import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        UserRepository userRepository = new UserRepository();
        AccountRepository accountRepository = new AccountRepository();
        TransactionRepository transactionRepository = new TransactionRepository();

        AuthService authService = new AuthService(userRepository, accountRepository);
        PaymentService paymentService = new PaymentService(accountRepository, transactionRepository);

        Scanner scanner = new Scanner(System.in);
        User loggedUser = null;

        while (true) {
            if (loggedUser == null){
                IO.println("\n1 - Criar conta | 2 - Entrar | 0 - Sair");
                String option = scanner.nextLine();

            if (option.equals("1")){
                IO.println("Email: ");
                String email = scanner.nextLine();
                IO.print("Password: ");
                String password = scanner.nextLine();

            }

            }
        }



    }
}