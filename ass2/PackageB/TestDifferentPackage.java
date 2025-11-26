package ass2.PackageB;

import ass2.PackageA.Customer;

public class TestDifferentPackage {
    public static void main(String[] args) {

        Customer c = new Customer();

        System.out.println("\nAccessing from DIFFERENT package:");

        System.out.println(c.publicVar);    // ✔ accessible

        // The following will cause errors:
        // System.out.println(c.privateVar);     // ❌ private → not accessible
        // System.out.println(c.protectedVar);   // ❌ not subclass → not accessible
        // System.out.println(c.defaultVar);     // ❌ default → not accessible
    }
}
