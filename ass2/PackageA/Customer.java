package ass2.PackageA;

public class Customer {

    public String publicVar = "Public Variable";          // Accessible everywhere
    private String privateVar = "Private Variable";        // Accessible only in this class
    protected String protectedVar = "Protected Variable";  // Accessible in same package and subclasses
    String defaultVar = "Default Variable";                // Accessible only in same package

    public void show() {
        System.out.println("Inside Customer class:");
        System.out.println(publicVar);
        System.out.println(privateVar);
        System.out.println(protectedVar);
        System.out.println(defaultVar);
    }
}
