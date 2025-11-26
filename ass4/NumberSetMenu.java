package ass4;

import java.io.*;
import java.util.*;

public class NumberSetMenu {
    static int[] numbers = new int[10];
    static boolean loaded = false;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Load 10 Random 2-digit Integers");
            System.out.println("2. Save Numbers to File");
            System.out.println("3. Display Numbers");
            System.out.println("4. Sum of Numbers");
            System.out.println("5. Average of Numbers");
            System.out.println("6. Maximum Number");
            System.out.println("7. Minimum Number");
            System.out.println("8. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch(choice) {
                case 1: loadNumbers(); break;
                case 2: saveNumbers(); break;
                case 3: displayNumbers(); break;
                case 4: System.out.println("Sum = " + sumNumbers()); break;
                case 5: System.out.println("Average = " + avgNumbers()); break;
                case 6: System.out.println("Maximum = " + maxNumber()); break;
                case 7: System.out.println("Minimum = " + minNumber()); break;
                case 8: System.out.println("Exiting Program..."); break;
                default: System.out.println("Invalid Choice!"); 
            }

        } while(choice != 8);
        sc.close();
    }
    

    // Load random numbers
    public static void loadNumbers() {
        Random rand = new Random();
        System.out.println("\nGenerated Numbers:");
        for(int i=0; i<10; i++) {
            numbers[i] = rand.nextInt(90) + 10; // 10 to 99
            System.out.print(numbers[i] + " ");
        }
        System.out.println();
        loaded = true;
    }

    // Save numbers to file
    public static void saveNumbers() {
        if(!loaded) {
            System.out.println("Please load numbers first!");
            return;
        }
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter("number.txt"));
            for(int n : numbers) {
                bw.write(n + " ");
            }
            bw.close();
            System.out.println("Numbers saved to number.txt successfully!");
        } catch(IOException e) {
            System.out.println("Error while saving to file.");
        }
    }

    // Display numbers
    public static void displayNumbers() {
        if(!loaded) {
            System.out.println("Please load numbers first!");
            return;
        }
        System.out.println("Numbers:");
        for(int n : numbers) {
            System.out.print(n + " ");
        }
        System.out.println();
    }

    // Sum of numbers
    public static int sumNumbers() {
        int sum = 0;
        for(int n : numbers) sum += n;
        return sum;
    }

    // Average
    public static double avgNumbers() {
        return sumNumbers() / 10.0;
    }

    // Maximum
    public static int maxNumber() {
        int max = numbers[0];
        for(int n : numbers) if(n > max) max = n;
        return max;
    }

    // Minimum
    public static int minNumber() {
        int min = numbers[0];
        for(int n : numbers) if(n < min) min = n;
        return min;
    }
}

