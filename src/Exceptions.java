public class Exceptions {

    public static class EmailAlreadyExists extends RuntimeException{
        public EmailAlreadyExists(String message){
            super(message);
        }
    }

    public static class InvalidAmount extends RuntimeException{
        public InvalidAmount(String message){
            super (message);
        }
    }

    public static class InsufficientFunds extends RuntimeException{
        public InsufficientFunds(String message){
            super (message);
        }
    }

    public static class AccountNotFound extends RuntimeException{
        public AccountNotFound(String message){
            super (message);
        }
    }

    public static class InvalidTransfer extends RuntimeException{
        public InvalidTransfer(String message){
            super (message);
        }
    }

    public static class SelfTransfer extends RuntimeException{
        public SelfTransfer(String message){
            super (message);
        }
    }
}
