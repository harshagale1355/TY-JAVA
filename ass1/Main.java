import java.util.Scanner;

class Student {
    String name;
    int rollNo;
    double marks;
    
    // Method to input student details
    void inputDetails() {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter name: ");
        name = sc.nextLine();
        
        System.out.print("Enter roll number: ");
        rollNo = sc.nextInt();
        
        System.out.print("Enter marks: ");
        marks = sc.nextDouble();
        sc.close();
    }
    
    // Method to display student details
    void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Roll No: " + rollNo);
        System.out.println("Marks: " + marks);
    }
    
    // Method to check if student passed
    void checkPass() {
        if (marks > 40) {
            System.out.println("Result: PASS");
        } else {
            System.out.println("Result: FAIL");
        }
    }
}

public class Main {
    public static void main(String[] args) {
        // Create a student object
        Student student1 = new Student();
        
        // Input details
        System.out.println("Enter student details:");
        student1.inputDetails();
        
        // Display details
        System.out.println("\nStudent Information:");
        student1.displayDetails();
        student1.checkPass();
    }
}