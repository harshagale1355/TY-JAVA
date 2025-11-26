package practice;
import java.util.Scanner;

public class operation {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int choice;
        do{ 
            System.out.println("Enter 1:Volume of Cylinder\n");
            System.out.println("Enter 2:factorial\n");
            System.out.println("Enter 3:Amstrong number\n");
            System.out.println("Enter 4:Exit");
            choice=sc.nextInt();
            switch (choice) {
                case 1:
                    volumeOfCylinder(sc);
                    break;
                case 2:
                    factorial(sc);
                    break;
                case 3:
                    AmstrongNum(sc);
                    break;
            }
                
        }while(choice!=4);

        sc.close();
    }
    static void volumeOfCylinder(Scanner sc){
        double PI=3.14;
        System.out.println("Enter the radius :");
        int r=sc.nextInt();
        System.out.println("Enter the height :");
        int h=sc.nextInt();
        double Volume=PI*r*r*h;
        System.out.println("The volume of cylinder is "+Volume);
        
    }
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
    static void AmstrongNum(Scanner sc) {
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



