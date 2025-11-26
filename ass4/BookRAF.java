package ass4;

import java.io.*;
import java.util.Scanner;

class Book {
    int bookid;
    String bookname;
    float bookprice;
    int bookqty;

    public Book(int id, String name, float price, int qty) {
        this.bookid = id;
        this.bookname = name;
        this.bookprice = price;
        this.bookqty = qty;
    }
}

public class BookRAF {
    
    static final int NAME_SIZE = 20;      // fixed length for book name
    static final int RECORD_SIZE = 4 + (NAME_SIZE*2) + 4 + 4; 
    // id:int(4) + name:20 chars*2 bytes + price:float(4) + qty:int(4)

    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        RandomAccessFile raf = new RandomAccessFile("book.dat","rw");
        int ch;

        do {
            System.out.println("\n========= MENU =========");
            System.out.println("1. Add New Book");
            System.out.println("2. Search Book by Name");
            System.out.println("3. Display All Books & Total Cost");
            System.out.println("4. Exit");
            System.out.print("Enter choice : ");
            ch = sc.nextInt();
            sc.nextLine();

            switch(ch) {
                case 1: addRecord(raf, sc); break;
                case 2: searchBook(raf, sc); break;
                case 3: displayAll(raf); break;
                case 4: System.out.println("Exiting..."); break;
                default: System.out.println("Invalid Choice!");
            }
        } while(ch!=4);

        raf.close();
        sc.close();
    }

    // ----------- Add Record to Random Access File -----------
    public static void addRecord(RandomAccessFile raf, Scanner sc) throws Exception {
        System.out.print("Enter Book ID : ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Book Name : ");
        String name = sc.nextLine();
        System.out.print("Enter Book Price : ");
        float price = sc.nextFloat();
        System.out.print("Enter Book Quantity : ");
        int qty = sc.nextInt();

        // move to end of file
        raf.seek(raf.length());
        
        raf.writeInt(id);
        name = String.format("%-" + NAME_SIZE + "s", name); // pad name
        raf.writeChars(name);
        raf.writeFloat(price);
        raf.writeInt(qty);

        System.out.println("\n Book Added Successfully!");
    }

    // ----------- Search Book by Name -----------
    public static void searchBook(RandomAccessFile raf, Scanner sc) throws Exception {
        System.out.print("Enter book name to search : ");
        String name = sc.nextLine().toLowerCase();

        raf.seek(0);
        boolean found = false;

        while(raf.getFilePointer() < raf.length()) {
            int id = raf.readInt();
            String bname = readName(raf).trim();
            float price = raf.readFloat();
            int qty = raf.readInt();

            if(bname.toLowerCase().equals(name)) {
                System.out.println("\nBook Found:");
                System.out.println("ID: " + id + "  Name: " + bname + 
                                   "  Price: " + price + "  Qty: " + qty);
                found = true;
                break;
            }
        }
        if(!found) System.out.println("\nBook Not Found!");
    }

    // ----------- Display all books & total cost -----------
    public static void displayAll(RandomAccessFile raf) throws Exception {
        raf.seek(0);
        float total = 0;

        System.out.println("\n----- Book Details -----");
        while(raf.getFilePointer() < raf.length()) {
            int id = raf.readInt();
            String name = readName(raf).trim();
            float price = raf.readFloat();
            int qty = raf.readInt();
            
            System.out.println("ID: "+id+"  Name: "+name+"  Price: "+price+"  Qty: "+qty);
            total += price * qty;
        }
        System.out.println("\nTotal Cost of All Books = " + total);
    }

    // ----------- Helper to read fixed length name -----------
    public static String readName(RandomAccessFile raf) throws Exception {
        StringBuilder sb = new StringBuilder();
        for(int i=0;i<NAME_SIZE;i++)
            sb.append(raf.readChar());
        return sb.toString();
    }
}

