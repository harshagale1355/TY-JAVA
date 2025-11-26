package ass2.PackageA;

public class TestSamePackage {
    public static void main(String[] args) {

        Customer c = new Customer();

        System.out.println("\nAccessing from SAME package:");

        // public → accessible
        System.out.println(c.publicVar);

        // private → NOT accessible
        // System.out.println(c.privateVar); // ❌ ERROR

        // protected → accessible (same package)
        System.out.println(c.protectedVar);

        // default → accessible
        System.out.println(c.defaultVar);
    }
}
