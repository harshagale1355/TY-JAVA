import java.util.Scanner;
import java.util.Arrays;
import java.util.Collections;

public class CountrySort {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input number of countries
        System.out.print("Enter number of countries: ");
        int n = sc.nextInt();
        sc.nextLine(); // clear buffer

        String[] countries = new String[n];

        // Accept country names
        System.out.println("Enter country names:");
        for (int i = 0; i < n; i++) {
            countries[i] = sc.nextLine();
        }

        // Sort in descending order (reverse alphabetical)
        Arrays.sort(countries, Collections.reverseOrder());

        // Display sorted names
        System.out.println("\nCountries in descending order:");
        for (String c : countries) {
            System.out.println(c);
        }

        sc.close();
    }
}
