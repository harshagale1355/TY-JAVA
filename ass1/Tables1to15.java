public class Tables1to15 {
    public static void main(String[] args) {

        for (int i = 1; i <= 15; i++) {     // table number
            System.out.println("Table of " + i + ":");

            for (int j = 1; j <= 10; j++) { // multiply up to 10
                System.out.println(i + " x " + j + " = " + (i * j));
            }

            System.out.println(); // blank line for readability
        }
    }
}
