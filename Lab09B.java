import java.io.FileReader;
import java.io.IOException;

public class Lab09B {
    public static void main(String[] args) {

            String fileName = "input1.txt";

            try (FileReader reader = new FileReader(fileName)) {
                int ch;
                    System.out.println("Encrypted Content:");
                    while ((ch = reader.read()) != -1) 
                        System.out.print((char) (ch + 3)); 
                    System.out.println(); 

            } 
        catch (IOException e) {
                    System.out.println("Error: " + e.getMessage());
            }
       }
}