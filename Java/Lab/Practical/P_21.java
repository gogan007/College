import java.io.*;
import java.util.Random;

public class P_21 {
    public static void main(String[] args) {
        String fileName = "123.txt";
        int numberOfIntegers = 150;
        Random random = new Random();

        try {
            // Create a File object
            File f = new File("C:\\Users\\gogan\\OneDrive\\Desktop\\123.txt");

            // Create the file if it doesn't exist
            if (!f.exists()) {
                f.createNewFile();
            }

            // Use FileWriter in append mode
            FileWriter fw = new FileWriter(f, true);
            BufferedWriter bw = new BufferedWriter(fw);
            PrintWriter pw = new PrintWriter(bw);

            // Write 150 random integers separated by spaces
            for (int i = 0; i < numberOfIntegers; i++) {
                int randomInt = random.nextInt(1000); // Generates a random integer between 0 and 999
                pw.print(randomInt + " ");
            }

            // Add a newline after writing the integers
            pw.println();

            // Close the writer
            pw.close();

            System.out.println("Successfully wrote " + numberOfIntegers + " random integers to " + fileName);
        } catch (IOException e) {
            System.err.println("An error occurred while writing to the file: " + e.getMessage());
        }
    }
}
