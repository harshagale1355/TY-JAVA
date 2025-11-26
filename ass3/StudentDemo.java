package ass3;

import java.util.Scanner;

// -------- Interface --------
interface Department {
    String deptName = "Computer Science"; // interface variables are public static by default
    String deptHead = "Dr. Sharma";

    void printDepartmentDetails();
}

// -------- Hostel Class --------
class Hostel {
    String hostelName;
    String hostelLocation;
    int numberOfRooms;

    Hostel(String name, String location, int rooms) {
        hostelName = name;
        hostelLocation = location;
        numberOfRooms = rooms;
    }

    void printHostelDetails() {
        System.out.println("Hostel Name        : " + hostelName);
        System.out.println("Hostel Location    : " + hostelLocation);
        System.out.println("No. of Rooms       : " + numberOfRooms);
    }
}

// -------- Student Class (Inheritance + Interface) --------
class Student extends Hostel implements Department {
    String studentName;
    String regNo;
    String electiveSubject;
    double avgMarks;

    Student(String hostelName, String hostelLocation, int rooms,
            String studentName, String regNo, String electiveSubject, double avgMarks) {

        super(hostelName, hostelLocation, rooms); // call parent constructor
        this.studentName = studentName;
        this.regNo = regNo;
        this.electiveSubject = electiveSubject;
        this.avgMarks = avgMarks;
    }

    public void printDepartmentDetails() {
        System.out.println("Department Name    : " + deptName);
        System.out.println("Department Head    : " + deptHead);
    }

    void printData() {
        System.out.println("\n======= Student Details =======");
        System.out.println("Student Name       : " + studentName);
        System.out.println("Registration No.   : " + regNo);
        System.out.println("Elective Subject   : " + electiveSubject);
        System.out.println("Average Marks      : " + avgMarks);

        System.out.println("----- Hostel Details -----");
        printHostelDetails();

        System.out.println("----- Department Details -----");
        printDepartmentDetails();
        System.out.println("================================\n");
    }
}

// -------- Driver Class (Menu Driven Program) --------
public class StudentDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Student students[] = new Student[50];
        int count = 0;

        while (true) {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Admit New Student");
            System.out.println("2. Migrate a Student (Remove)");
            System.out.println("3. Display Student Details (Search by Reg No)");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch (choice) {

                case 1: // Admit Student
                    System.out.print("Enter Student Name: ");
                    String name = sc.nextLine();
                    
                    System.out.print("Enter Registration No.: ");
                    String reg = sc.nextLine();

                    System.out.print("Enter Elective Subject: ");
                    String subject = sc.nextLine();

                    System.out.print("Enter Average Marks: ");
                    double marks = sc.nextDouble();
                    sc.nextLine();

                    System.out.print("Enter Hostel Name: ");
                    String hname = sc.nextLine();

                    System.out.print("Enter Hostel Location: ");
                    String hloc = sc.nextLine();

                    System.out.print("Enter Number of Rooms: ");
                    int rooms = sc.nextInt();

                    students[count++] = new Student(hname, hloc, rooms, name, reg, subject, marks);
                    System.out.println("\n✔ Student Admitted Successfully!");
                    break;

                case 2: // Migrate Student
                    System.out.print("Enter Registration No. to remove: ");
                    String r = sc.nextLine();
                    boolean found = false;

                    for (int i = 0; i < count; i++) {
                        if (students[i].regNo.equals(r)) {
                            for (int j = i; j < count-1; j++)
                                students[j] = students[j+1];
                            count--;
                            found = true;
                            System.out.println("✔ Student Migrated Successfully!");
                            break;
                        }
                    }
                    if (!found) System.out.println("✘ Student Not Found!");
                    break;

                case 3: // Display Student
                    System.out.print("Enter Registration No. to search: ");
                    String search = sc.nextLine();
                    boolean match = false;

                    for (int i = 0; i < count; i++) {
                        if (students[i].regNo.equals(search)) {
                            students[i].printData();
                            match = true;
                            break;
                        }
                    }
                    if (!match) System.out.println("✘ No student found with this registration!");
                    break;

                case 4:
                    System.out.println("Exiting Program...");
                    return;

                default:
                    System.out.println("Invalid Choice! Try Again...");
            }
            sc.close();
        }
   
    }
  
}

