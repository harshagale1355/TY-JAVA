package ass4;

import java.io.*;
import java.util.Scanner;

public class FileCopyAddText {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Accept filenames from user
        System.out.print("Enter Source File Name : ");
        String file1 = sc.nextLine();

        System.out.print("Enter Destination File Name : ");
        String file2 = sc.nextLine();

        try {
            // Reader for first file
            BufferedReader br = new BufferedReader(new FileReader(file1));

            // Writer for second file
            BufferedWriter bw = new BufferedWriter(new FileWriter(file2));

            String line;

            // Copy contents line by line
            while ((line = br.readLine()) != null) {
                bw.write(line);
                bw.newLine();
            }

            // Add comment at end
            bw.write("End of File");

            br.close();
            bw.close();
            sc.close();

            System.out.println("\nFile Copied Successfully!");
            System.out.println("Message 'End of File' added in " + file2);

        } catch (IOException e) {
            System.out.println("\nError while copying the file.");
        }
    }
}

