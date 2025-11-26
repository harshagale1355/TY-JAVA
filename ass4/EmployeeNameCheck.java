package ass4;

import java.util.Scanner;

// User-defined exception
class InvalidNameException extends Exception {
    InvalidNameException(String msg) {
        super(msg);
    }
}

public class EmployeeNameCheck {
    // Method to validate name
    public static void validateName(String name) throws InvalidNameException {
        if (!name.matches("[a-zA-Z]+")) {  // only letters allowed
            throw new InvalidNameException("❌ Name is Invalid!");
        } else {
            System.out.println("✔ Name is Valid: " + name);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Employee Name: ");
        String name = sc.nextLine();
        sc.close();

        try {
            validateName(name);
        } catch (InvalidNameException e) {
            System.out.println(e.getMessage());
        }
    }
    
}

