package ass2;

import java.util.Scanner;

public class NameFormat {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input
        System.out.print("Enter First Name: ");
        String first = sc.nextLine().trim();

        System.out.print("Enter Middle Name: ");
        String middle = sc.nextLine().trim();

        System.out.print("Enter Last Name: ");
        String last = sc.nextLine().trim();

        // Make middle name: First letter capital
        if (middle.length() > 0) {
            middle = middle.substring(0, 1).toUpperCase() + middle.substring(1).toLowerCase();
        }

        // Output format: Last, First Middle
        System.out.println("\nFormatted Name:");
        System.out.println(last + ", " + first + " " + middle);

        sc.close();
    }
}
