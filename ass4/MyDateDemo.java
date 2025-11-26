package ass4;

import java.util.Scanner;

// User-defined exception
class InvalidDateException extends Exception {
    InvalidDateException(String msg) {
        super(msg);
    }
}

class MyDate {
    int day, month, year;

    // Default constructor
    MyDate() {
        day = 1;
        month = 1;
        year = 2000;
    }

    // Parameterized constructor
    MyDate(int d, int m, int y) throws InvalidDateException {
        if (!isValid(d, m, y))
            throw new InvalidDateException("❌ Invalid Date: " + d + "/" + m + "/" + y);

        day = d;
        month = m;
        year = y;
    }

    // Method to accept date from user
    void accept() throws InvalidDateException {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Day: ");
        int d = sc.nextInt();
        System.out.print("Enter Month: ");
        int m = sc.nextInt();
        System.out.print("Enter Year: ");
        int y = sc.nextInt();
        sc.close();

        if (!isValid(d, m, y))
            throw new InvalidDateException("❌ Invalid Date: " + d + "/" + m + "/" + y);

        day = d;
        month = m;
        year = y;
        
    }

    // Method to display date
    void display() {
        System.out.println("Date: " + day + "/" + month + "/" + year);
    }

    // Helper method to validate date
    boolean isValid(int d, int m, int y) {
        if (m < 1 || m > 12 || d < 1) return false;

        int[] daysInMonth = {31, (isLeapYear(y) ? 29 : 28), 31, 30, 31, 30, 
                             31, 31, 30, 31, 30, 31};

        return d <= daysInMonth[m - 1];
    }

    // Check leap year
    boolean isLeapYear(int y) {
        return (y % 4 == 0 && y % 100 != 0) || (y % 400 == 0);
    }
}

// -------- Driver Class --------
public class MyDateDemo {
    public static void main(String[] args) {
        try {
            MyDate date = new MyDate();
            date.accept();  // Accept date from user
            date.display();
        } catch (InvalidDateException e) {
            System.out.println(e.getMessage());
        }
    }
}

