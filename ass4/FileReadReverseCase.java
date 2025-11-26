package ass4;

import java.io.*;

public class FileReadReverseCase {
    public static void main(String[] args) {
        String fileName = "sample.txt";
        String content = "";

        try {
            // Read file using FileReader and BufferedReader
            BufferedReader br = new BufferedReader(new FileReader(fileName));
            String line;

            while((line = br.readLine()) != null) {
                content += line + "\n";  // store file content
            }
            br.close();

            System.out.println("----- Original File Content -----");
            System.out.println(content);

            // Display Reverse Order
            System.out.println("----- File Content in Reverse -----");
            for(int i = content.length() - 1; i >= 0; i--) {
                System.out.print(content.charAt(i));
            }
            System.out.println("\n");

            // Display in UPPERCASE
            System.out.println("----- File Content in UPPERCASE -----");
            System.out.println(content.toUpperCase());

        } catch (IOException e) {
            System.out.println("Error reading file...");
        }
    }
}

