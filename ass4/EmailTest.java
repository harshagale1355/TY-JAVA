package ass4;

// Custom Exception for Username
class InvalidUsernameException extends Exception {
    public InvalidUsernameException(String msg) {
        super(msg);
    }
}

// Custom Exception for Password
class InvalidPasswordException extends Exception {
    public InvalidPasswordException(String msg) {
        super(msg);
    }
}

class EmailId {
    String username;
    String password;

    // Default Constructor
    EmailId() {
        username = "";
        password = "";
    }

    // Parameterized Constructor
    EmailId(String username, String password) throws InvalidUsernameException, InvalidPasswordException {
        if (!username.contains("@") || !username.endsWith(".com")) {
            throw new InvalidUsernameException("❌ Invalid Username (Must contain @ and end with .com)");
        }
        if (password.length() < 6) {
            throw new InvalidPasswordException("❌ Invalid Password (Minimum 6 characters required)");
        }

        this.username = username;
        this.password = password;
        System.out.println("✔ Login Successful!");
    }
}

public class EmailTest {
    public static void main(String[] args) {

        try {
            if (args.length < 2) {
                System.out.println("Usage: java EmailTest <username> <password>");
                return;
            }

            String user = args[0];
            String pass = args[1];

            EmailId obj = new EmailId(user, pass);

            System.out.println("\nUsername : " + obj.username);
            System.out.println("Password : " + obj.password);

        } catch (InvalidUsernameException | InvalidPasswordException e) {
            System.out.println(e.getMessage());
        }
    }
}

