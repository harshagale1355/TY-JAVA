package ass3;

class Product {
    int product_id;
    String product_name;
    double product_cost;
    int product_quantity;

    static int count = 0; // to count objects

    Product(int id, String name, double cost, int qty) {
        product_id = id;
        product_name = name;
        product_cost = cost;
        product_quantity = qty;
        count++;
    }

    void display() {
        double final_cost = product_cost;

        // 10% discount if cost > 1000
        if (product_cost > 1000) {
            final_cost = product_cost - (product_cost * 0.10);
        }

        System.out.println("Product ID : " + product_id);
        System.out.println("Product Name : " + product_name);
        System.out.println("Product Cost : " + final_cost);
        System.out.println("Product Quantity : " + product_quantity);
        System.out.println("-----------------------------------");
    }
}

public class ProductMain {
    public static void main(String[] args) {
        
        Product p1 = new Product(101, "Keyboard", 1200, 2);
        Product p2 = new Product(102, "Mouse", 800, 3);
        Product p3 = new Product(103, "Headphone", 1500, 1);

        p1.display();
        p2.display();
        p3.display();

        System.out.println("Total products created: " + Product.count);
    }
}
