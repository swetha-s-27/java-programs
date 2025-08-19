import java.util.Scanner;

public class Lab08 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int ch;
        do {
            System.out.println("\nException Handling Menu:");
            System.out.println("1. ArithmeticException");
            System.out.println("2. ArrayIndexOutOfBoundsException");
            System.out.println("3. NullPointerException");
            System.out.println("4. StringIndexOutOfBoundsException");
            System.out.println("5. NegativeArraySizeException");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            ch = sc.nextInt();

            switch (ch) {
                case 1:
                    try {
                        int result = 10 / 0;
                    } catch (ArithmeticException e) {
                        System.out.println("Caught ArithmeticException: " + e.getMessage());
                    }
                    break;
                case 2:
                    try {
                        int[] arr = new int[5];
                        System.out.println(arr[10]);
                    } catch (ArrayIndexOutOfBoundsException e) {
                        System.out.println("Caught ArrayIndexOutOfBoundsException: " + e.getMessage());
                    }
                    break;
                case 3:
                    try {
                        String str = null;
                        System.out.println(str.length());
                    } catch (NullPointerException e) {
                        System.out.println("Caught NullPointerException: " + e.getMessage());
                    }
                    break;
                case 4:
                    try {
                        String str = "Java";
                        System.out.println(str.charAt(10));
                    } catch (StringIndexOutOfBoundsException e) {
                        System.out.println("Caught StringIndexOutOfBoundsException: " + e.getMessage());
                    }
                    break;
                case 5:
                    try {
                        int[] arr = new int[-5];
                    } catch (NegativeArraySizeException e) {
                        System.out.println("Caught NegativeArraySizeException: " + e.getMessage());
                    }
                    break;
                case 6:
                    System.out.println("Exiting program...");
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        } while (ch != 6);
        sc.close();
    }
}
