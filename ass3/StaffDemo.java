package ass3;

import java.util.Scanner;

// abstract class
abstract class Staff {
    protected int id;
    protected String name;

    // parameterized constructor
    Staff(int id, String name) {
        this.id = id;
        this.name = name;
    }

    // abstract method to be implemented by subclass
    abstract void display();
}

// subclass
class OfficeStaff extends Staff {
    String department;

    OfficeStaff(int id, String name, String department) {
        super(id, name); // calling parent constructor
        this.department = department;
    }

    // overriding display method
    void display() {
        System.out.println("ID: " + id + ", Name: " + name + ", Department: " + department);
    }
}

// main class
public class StaffDemo {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of staff: ");
        int n = sc.nextInt();

        OfficeStaff[] staff = new OfficeStaff[n];

        // taking input
        for(int i = 0; i < n; i++) {
            System.out.println("\nEnter details for staff " + (i+1));
            System.out.print("Enter ID: ");
            int id = sc.nextInt();
            sc.nextLine(); // clear buffer

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Department: ");
            String dept = sc.nextLine();

            staff[i] = new OfficeStaff(id, name, dept);
        }

        // displaying details
        System.out.println("\n----- Staff Details -----");
        for(OfficeStaff s : staff) {
            s.display();
        }

        sc.close();
    }
}

