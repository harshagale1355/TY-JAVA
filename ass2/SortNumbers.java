package ass2;

public class SortNumbers {
    public static void main(String[] args) {

        if(args.length < 5) {
            System.out.println("Please enter 5 numbers!");
            return;
        }

        int numbers[] = new int[5];

        // Convert String arguments to integers
        for(int i = 0; i < 5; i++) {
            numbers[i] = Integer.parseInt(args[i]);
        }

        // Sorting (Simple Bubble Sort)
        for(int i = 0; i < 5; i++) {
            for(int j = i+1; j < 5; j++) {
                if(numbers[i] > numbers[j]) {
                    int temp = numbers[i];
                    numbers[i] = numbers[j];
                    numbers[j] = temp;
                }
            }
        }

        // Display Sorted Numbers
        System.out.println("Sorted Numbers:");
        for(int n : numbers) {
            System.out.print(n + " ");
        }
    }
}
