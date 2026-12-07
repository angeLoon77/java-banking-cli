import java.util.UUID;

public class AuthService {
    private final UserRepository userRepository;
    private final AccountRepository accountRepository;

    public AuthService(UserRepository userRepository, AccountRepository accountRepository) {
        this.userRepository = userRepository;
        this.accountRepository = accountRepository;
    }

    public void register(String email, String password) {
        if (userRepository.existsByEmail(email)) {
            throw new Exceptions.EmailAlreadyExists("Email is already being used");
        }
        User newUser = new User(email, password);
        userRepository.save(newUser);

        String accountNumber = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        Account newAccount = new Account(accountNumber, email);
        accountRepository.save(newAccount);

    }

    public User login(String email, String password) {
        User user = userRepository.findByEmail(email);

        if (user != null && user.userPassword().equals(password)) {
            return user;
        }
        return null;
    }
}

