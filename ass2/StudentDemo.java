package ass2;
import java.util.*;
import ass2.SY.SYMarks;
import ass2.TY.TYMarks;

class Student {
    int rollNumber;
    String name;
    SYMarks sy;
    TYMarks ty;

    Student(int r, String n, SYMarks sy, TYMarks ty) {
        this.rollNumber = r;
        this.name = n;
        this.sy = sy;
        this.ty = ty;
    }

    String calculateGrade() {
        int total = sy.ComputerTotal + ty.Theory + ty.Practicals;

        if (total >= 70)
            return "A";
        else if (total >= 60)
            return "B";
        else if (total >= 50)
            return "C";
        else if (total >= 40)
            return "Pass Class";
        else
            return "FAIL";
    }

    void display() {
        System.out.println("\n-----------------------------");
        System.out.println("Roll No   : " + rollNumber);
        System.out.println("Name      : " + name);
        System.out.println("SY Marks  : " + sy.ComputerTotal);
        System.out.println("TY Theory : " + ty.Theory);
        System.out.println("TY Practicals : " + ty.Practicals);
        System.out.println("Grade     : " + calculateGrade());
        System.out.println("-----------------------------");
    }
}

public class StudentDemo {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        Student[] students = new Student[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for Student " + (i + 1));

            System.out.print("Roll Number: ");
            int roll = sc.nextInt();

            System.out.print("Name: ");
            String name = sc.next();

            System.out.print("SY Computer Marks: ");
            int cym = sc.nextInt();

            System.out.print("SY Maths Marks: ");
            int syMath = sc.nextInt();

            System.out.print("SY Electronics Marks: ");
            int syElec = sc.nextInt();

            System.out.print("TY Theory Marks: ");
            int tyTheory = sc.nextInt();

            System.out.print("TY Practical Marks: ");
            int tyPrac = sc.nextInt();

            SYMarks sy = new SYMarks(cym, syMath, syElec);
            TYMarks ty = new TYMarks(tyTheory, tyPrac);

            students[i] = new Student(roll, name, sy, ty);
        }

        System.out.println("\n===== STUDENT RESULTS =====");
        for (Student s : students) {
            s.display();
        }

        sc.close();
    }
}
