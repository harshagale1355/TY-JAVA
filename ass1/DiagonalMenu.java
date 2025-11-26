import java.util.Scanner;

public class DiagonalMenu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input matrix size
        System.out.print("Enter size of square matrix (n x n): ");
        int n = sc.nextInt();

        int[][] arr = new int[n][n];

        // Accept matrix elements
        System.out.println("Enter matrix elements:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        int choice;
        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Sum of Diagonal Elements");
            System.out.println("2. Sum of Upper Diagonal Elements");
            System.out.println("3. Sum of Lower Diagonal Elements");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    int diag = 0;
                    for (int i = 0; i < n; i++) {
                        diag += arr[i][i];
                    }
                    System.out.println("Sum of diagonal elements = " + diag);
                    break;

                case 2:
                    int upper = 0;
                    for (int i = 0; i < n; i++) {
                        for (int j = i + 1; j < n; j++) {
                            upper += arr[i][j];
                        }
                    }
                    System.out.println("Sum of upper diagonal elements = " + upper);
                    break;

                case 3:
                    int lower = 0;
                    for (int i = 1; i < n; i++) {
                        for (int j = 0; j < i; j++) {
                            lower += arr[i][j];
                        }
                    }
                    System.out.println("Sum of lower diagonal elements = " + lower);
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
}
