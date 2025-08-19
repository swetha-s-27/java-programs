import java.util.*;

public class Lab10 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        //  LinkedList with User Input 
        System.out.println("=== Cart (LinkedList) ===");

        LinkedList<String> cartItems = new LinkedList<>();
        LinkedList<Double> itemPrices = new LinkedList<>();

        System.out.print("Enter number of items to add to cart: ");
        int n = scanner.nextInt();
        scanner.nextLine();  // Consume newline

        for (int i = 0; i < n; i++) {
            System.out.print("Enter item name: ");
            String item = scanner.nextLine();
            cartItems.add(item);

            System.out.print("Enter price of " + item + ": ");
            double price = scanner.nextDouble();
            itemPrices.add(price);
            scanner.nextLine(); // Consume newline
        }

        System.out.println("\nCart Items: " + cartItems);
        System.out.println("Prices: " + itemPrices);

        double total = 0;
        for (double price : itemPrices) {
            total += price;
        }
        System.out.println("Total Cost: Rs." + total);
        System.out.println("Average spending in this shopping: Rs." + (total / itemPrices.size()));

        // LinkedHashSet with User Input 
        System.out.println("\n=== Product Categories (LinkedHashSet) ===");

        LinkedHashSet<String> categories = new LinkedHashSet<>();

        System.out.print("Enter number of categories: ");
        int c = scanner.nextInt();
        scanner.nextLine();

        for (int i = 0; i < c; i++) {
            System.out.print("Enter category: ");
            String category = scanner.nextLine();
            categories.add(category);  // Duplicates automatically ignored
        }

        System.out.println("\nUnique Categories: " + categories);
        System.out.println("Total Unique Categories: " + categories.size());

        scanner.close();
    }
}
