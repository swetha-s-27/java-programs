import java.util.Scanner;

// Custom exception for marks out of range
class MarkOutOfRangeException extends Exception {
    public MarkOutOfRangeException(String message) {
        super(message);
    }
}

// Custom exception for string mismatch
class StringNotMatchException extends Exception {
    public StringNotMatchException(String message) {
        super(message);
    }
}

public class Lab08B {
    // Method to check mark range
    static void checkMark(int mark) throws MarkOutOfRangeException {
        if (mark < 0 || mark > 100) {
            throw new MarkOutOfRangeException("Error: Mark " + mark + " is out of valid range (0-100)!");
        } else {
            System.out.println("Valid mark: " + mark);
        }
    }

    // Method to check string match
    static void checkString(String input) throws StringNotMatchException {
        if (!"INDIA".equalsIgnoreCase(input.trim())) {
            throw new StringNotMatchException("Error: String does not match 'INDIA'!");
        } else {
            System.out.println("String matched successfully: " + input);
        }
    }

    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);

        // Taking user input for marks
        try {
            System.out.print("Enter the mark: ");
            int mark = sc.nextInt();
            checkMark(mark);
        } catch (MarkOutOfRangeException e) {
            System.out.println(e.getMessage());
        } catch (Exception e) {
            System.out.println("Invalid input! Please enter a valid integer.");
        }
        sc.nextLine(); // Consume newline

        // Taking user input for string
        try {
            System.out.print("Enter a string: ");
            String input = sc.nextLine();
            checkString(input);
        } catch (StringNotMatchException e) {
            System.out.println(e.getMessage());
        }

        sc.close();
    }
}
