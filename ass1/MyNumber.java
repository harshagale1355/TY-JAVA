/**
 * The MyNumber class stores a single integer value
 * and provides methods to check its numeric properties.
 */
public class MyNumber {

    /** Private data member to store the number */
    private int number;

    /**
     * Default constructor.
     * Initializes the number to 0.
     */
    public MyNumber() {
        this(0); // calling parameterized constructor
    }

    /**
     * Parameterized constructor.
     * Initializes the number to the given value.
     *
     * @param number The integer value to initialize with.
     */
    public MyNumber(int number) {
        this.number = number;
    }

    /**
     * Checks if the number is negative.
     * @return true if number < 0
     */
    public boolean isNegative() {
        return number < 0;
    }

    /**
     * Checks if the number is positive.
     * @return true if number > 0
     */
    public boolean isPositive() {
        return number > 0;
    }

    /**
     * Checks if the number is zero.
     * @return true if number == 0
     */
    public boolean isZero() {
        return number == 0;
    }

    /**
     * Checks if the number is odd.
     * @return true if number % 2 != 0
     */
    public boolean isOdd() {
        return number % 2 != 0;
    }

    /**
     * Checks if the number is even.
     * @return true if number % 2 == 0
     */
    public boolean isEven() {
        return number % 2 == 0;
    }

    /** Main method to test MyNumber using command-line arguments */
    public static void main(String[] args) {

        if (args.length == 0) {
            System.out.println("Please provide a number as a command-line argument.");
            return;
        }

        int value = Integer.parseInt(args[0]); // convert String → int

        MyNumber obj = new MyNumber(value);

        System.out.println("Number: " + value);
        System.out.println("Negative: " + obj.isNegative());
        System.out.println("Positive: " + obj.isPositive());
        System.out.println("Zero: " + obj.isZero());
        System.out.println("Odd: " + obj.isOdd());
        System.out.println("Even: " + obj.isEven());
    }
}
