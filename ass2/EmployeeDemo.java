package ass2;

class Employee {
    int id;
    String name;
    String deptname;
    double salary;

    // static counter for objects
    static int count = 0;

    // Default constructor
    Employee() {
        this.id = 0;
        this.name = "Not Given";
        this.deptname = "Not Given";
        this.salary = 0.0;

        count++;  // increase counter
        displayCount();
    }

    // Parameterized constructor
    Employee(int id, String name, String deptname, double salary) {
        this.id = id;
        this.name = name;
        this.deptname = deptname;
        this.salary = salary;

        count++; // increase counter
        displayCount();
    }

    // Static method to display count
    static void displayCount() {
        System.out.println("Total Employee Objects Created: " + count);
    }

    // Method to display employee details
    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Department: " + deptname);
        System.out.println("Salary: " + salary);
        System.out.println("---------------------------");
    }
}

public class EmployeeDemo {
    public static void main(String[] args) {

        Employee e1 = new Employee(101, "Harsh", "IT", 45000);
        e1.display();

        Employee e2 = new Employee(102, "Amit", "HR", 55000);
        e2.display();

        Employee e3 = new Employee(103, "Rohan", "Sales", 48000);
        e3.display();
    }
}

