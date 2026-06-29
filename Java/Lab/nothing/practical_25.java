import java.io.*;
import java.util.*;

public class practical_25{
    public static void main(String[] args) throws Exception {
        if (args.length != 1) {
            System.out.println("Usage: java Q25_UniqueWordsDescending filename");
            return;
        }

        File file = new File(args[0]);
        if (!file.exists()) {
            System.out.println("File not found.");
            return;
        }

        Set<String> words = new TreeSet<>(Collections.reverseOrder());
        Scanner input = new Scanner(file);
        while (input.hasNext()) {
            words.add(input.next().toLowerCase());
        }

        System.out.println("Non-duplicate words in descending order:");
        for (String word : words) {
            System.out.println(word);
        }
    }
}