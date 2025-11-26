package ass3;

// Marker Interface (Empty Interface)
interface Marker {}

class Product implements Marker {
    int product_id;
    String product_name;
    double product_cost;
    int product_quantity;

    static int count = 0;

    // Default Constructor
    Product() {
        product_id = 0;
        product_name = "Not Available";
        product_cost = 0.0;
        product_quantity = 0;
        count++;
    }

    // Parameterized Constructor
    Product(int id, String name, double cost, int qty) {
        product_id = id;
        product_name = name;
        product_cost = cost;
        product_quantity = qty;
        count++;
    }

    // Display Method
    void display() {
        System.out.println("Product ID       : " + product_id);
        System.out.println("Product Name     : " + product_name);
        System.out.println("Product Cost     : " + product_cost);
        System.out.println("Product Quantity : " + product_quantity);
        System.out.println("-------------------------------------");
    }
}

public class ProductDemo {
    public static void main(String[] args) {

        // Creating Multiple Objects
        Product p1 = new Product();
        Product p2 = new Product(101, "Laptop", 55000, 5);
        Product p3 = new Product(102, "Keyboard", 850, 20);

        // Display Details
        p1.display();
        p2.display();
        p3.display();

        // Display Object Count
        System.out.println("Total Objects Created: " + Product.count);
    }
}

