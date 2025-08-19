import java.io.*;
import java.util.Scanner;

public class Lab09A {

    public static int wordOccurrences(String filePath, String word) throws IOException {
        int count = 0;
        StringBuilder content = new StringBuilder();
        
        try (InputStream inp = new FileInputStream(filePath)) {
            int ch;
            while ((ch = inp.read()) != -1) {
                content.append((char) ch);
            }
        }
        
        String[] words = content.toString().split("\\W+"); 
        for (String w : words) {
            if (w.equalsIgnoreCase(word)) {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter the file path: ");
        String filePath = scanner.nextLine();
        
        System.out.print("Enter the word to search: ");
        String word = scanner.nextLine();
        
        try {
            // Count word occurrences
            int occurrences = wordOccurrences(filePath, word);
            System.out.println("The word '" + word + "' appears " + occurrences + " times in the file.");
        } catch (IOException e) {
            System.out.println("An error occurred: " + e.getMessage());
        }
        
        scanner.close();
    }
}
