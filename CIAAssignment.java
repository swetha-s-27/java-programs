import java.util.Scanner;

class ShoppingCart {
    static final int MAX_PRODUCTS = 5;  
    static String[] productNames = {"Laptop", "Phone", "Tablet", "Headphones", "Smartwatch"};
    static double[] productPrices = {50000.0, 15000.0, 29000.0, 1200.0, 1000.0};
    static int[] cartQuantities = new int[MAX_PRODUCTS]; 

    static void displayProducts() {
        System.out.println("\nAvailable Products:");
        for (int i = 0; i < MAX_PRODUCTS; i++) {
            System.out.println((i + 1) + ". " + productNames[i] + " - Rs." + productPrices[i]);
        }
    }

    static void addToCart(int productIndex, int quantity) {
        if (productIndex >= 0 && productIndex < MAX_PRODUCTS) {
            cartQuantities[productIndex] += quantity;
            System.out.println(quantity + " x " + productNames[productIndex] + " added to the cart.");
        } else {
            System.out.println("Invalid product selection.");
        }
    }

    static void viewCart() {
        System.out.println("\nYour Shopping Cart:");
        double total = 0;
        boolean empty = true;

        for (int i = 0; i < MAX_PRODUCTS; i++) {
            if (cartQuantities[i] > 0) {
                empty = false;
                double cost = cartQuantities[i] * productPrices[i];
                total += cost;
                System.out.println(productNames[i] + " - Quantity: " + cartQuantities[i] + " - Cost: Rs." + cost);
            }
        }

        if (empty) {
            System.out.println("Your cart is empty.");
        } else {
            System.out.println("Total Price: Rs. " + total);
        }
    }

    static void checkout() {
        viewCart();
        System.out.println("\nChecking out... Thank you for your purchase!");
        for (int i = 0; i < MAX_PRODUCTS; i++) {
            cartQuantities[i] = 0; // Empty the cart after checkout
        }
    }
}

// Main class 
public class CIAAssignment  {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int ch, quantity;

        while (true) {
            System.out.println("\n1. View Products");
            System.out.println("2. Add to Cart");
            System.out.println("3. View Cart");
            System.out.println("4. Checkout");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");
            ch = sc.nextInt();

            switch (ch) {
                case 1:
                    ShoppingCart.displayProducts();
                    break;
                case 2:
                    ShoppingCart.displayProducts();
                    System.out.print("Enter product number: ");
                    int productIndex = sc.nextInt() - 1;
                    System.out.print("Enter quantity: ");
                    quantity = sc.nextInt();
                    ShoppingCart.addToCart(productIndex, quantity);
                    break;
                case 3:
                    ShoppingCart.viewCart();
                    break;
                case 4:
                    ShoppingCart.checkout();
                    break;
                case 5:
                    System.out.println("Exiting... Have a nice day!");
                    return;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
