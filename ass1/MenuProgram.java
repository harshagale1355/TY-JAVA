import java.util.Scanner;

public class MenuProgram {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Volume of Cylinder");
            System.out.println("2. Factorial");
            System.out.println("3. Armstrong Number");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    volumeOfCylinder(sc);
                    break;

                case 2:
                    factorial(sc);
                    break;

                case 3:
                    checkArmstrong(sc);
                    break;

                case 4:
                    System.out.println("Exiting... Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 4);

        sc.close();
    }

    // ------------------ Volume of Cylinder ------------------
    static void volumeOfCylinder(Scanner sc) {
        System.out.print("Enter radius (r): ");
        double r = sc.nextDouble();

        System.out.print("Enter height (h): ");
        double h = sc.nextDouble();

        double volume = Math.PI * r * r * h;
        System.out.println("Volume of Cylinder = " + volume);
    }

    // ------------------ Factorial ------------------
    static void factorial(Scanner sc) {
        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        long fact = 1;
        for (int i = 1; i <= n; i++) {
            fact *= i;
        }

        System.out.println("Factorial of " + n + " = " + fact);
    }

    // ------------------ Armstrong Check ------------------
    static void checkArmstrong(Scanner sc) {
        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        int original = num;
        int sum = 0;

        while (num != 0) {
            int digit = num % 10;
            sum += digit * digit * digit;
            num /= 10;
        }

        if (sum == original)
            System.out.println(original + " is an Armstrong number.");
        else
            System.out.println(original + " is NOT an Armstrong number.");
    }
}
