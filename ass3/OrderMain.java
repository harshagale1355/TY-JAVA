package ass3;

import java.util.Scanner;

abstract class Order {
    int id;
    String description;

    abstract void accept();
    abstract void display();
}

class PurchaseOrder extends Order {
    String customerName;

    void accept() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Purchase Order ID: ");
        id = sc.nextInt();
        sc.nextLine(); 
        System.out.print("Enter Description: ");
        description = sc.nextLine();
        System.out.print("Enter Customer Name: ");
        customerName = sc.nextLine();
        System.out.println();
        sc.close();
    }

    void display() {
        System.out.println("----- Purchase Order Details -----");
        System.out.println("Order ID: " + id);
        System.out.println("Description: " + description);
        System.out.println("Customer Name: " + customerName);
        System.out.println("----------------------------------\n");
    }
}

class SalesOrder extends Order {
    String vendorName;

    void accept() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Sales Order ID: ");
        id = sc.nextInt();
        sc.nextLine(); 
        System.out.print("Enter Description: ");
        description = sc.nextLine();
        System.out.print("Enter Vendor Name: ");
        vendorName = sc.nextLine();
        System.out.println();
        sc.close();
    }

    void display() {
        System.out.println("----- Sales Order Details -----");
        System.out.println("Order ID: " + id);
        System.out.println("Description: " + description);
        System.out.println("Vendor Name: " + vendorName);
        System.out.println("--------------------------------\n");
    }
}


public class OrderMain {
    public static void main(String[] args) {

        PurchaseOrder p[] = new PurchaseOrder[3];
        SalesOrder s[] = new SalesOrder[3];

        // Accept 3 Purchase Orders
        for(int i=0; i<3; i++) {
            p[i] = new PurchaseOrder();
            System.out.println("Enter details for Purchase Order "+(i+1));
            p[i].accept();
        }

        // Accept 3 Sales Orders
        for(int i=0; i<3; i++) {
            s[i] = new SalesOrder();
            System.out.println("Enter details for Sales Order "+(i+1));
            s[i].accept();
        }

        // Display Purchase Orders
        System.out.println("\n======= Purchase Orders =======");
        for(int i=0; i<3; i++)
            p[i].display();

        // Display Sales Orders
        System.out.println("\n======= Sales Orders =======");
        for(int i=0; i<3; i++)
            s[i].display();
    }
}
