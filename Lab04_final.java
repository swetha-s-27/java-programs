import java.util.Scanner;

class OneDimArray {
    String[] productNames = {"Laptop", "Smartphone", "Headphones", "Smartwatch", "Tablet"};
    int[] productPrices = {50000, 30000, 2000, 25000, 15000};
    
    void displayProducts() {
        System.out.println("Available Products:");
        for (int i = 0; i < productPrices.length; i++) {
            System.out.println("Product " + (i + 1) + ": " + productNames[i] + " - Price: Rs." + productPrices[i]);
        }
    }
    
    void applyDiscount(int discountPercentage) {
        System.out.println("Applying " + discountPercentage + "% discount...");
        for (int i = 0; i < productPrices.length; i++) {
            productPrices[i] -= (productPrices[i] * discountPercentage / 100);
        }
        System.out.println("Discount applied successfully.");
    }
}

class TwoDArray {
    int[][] orderAmounts = {
        {101, 50000},
        {102, 30000},
        {103, 25000},
        {104, 15000}
    };
    
    void displayOrders() {
        System.out.println("Order Details:");
        for (int i = 0; i < orderAmounts.length; i++) {
            System.out.println("Order ID: " + orderAmounts[i][0] + ", Amount: Rs." + orderAmounts[i][1]);
        }
    }
    
    void calculateTotalRevenue() {
        int totalRevenue = 0;
        for (int i = 0; i < orderAmounts.length; i++) {
            totalRevenue += orderAmounts[i][1];
        }
        System.out.println("Total Revenue: Rs." + totalRevenue);
    }
}

class JaggedArray {
    int[][] customerSpending = {
        {101, 50000, 10000},
        {102, 30000},
        {103, 25000, 5000, 8000},
        {104, 15000, 2000}
    };
    
    void displayCustomerSpending() {
        System.out.println("Customer Spending Records:");
        for (int i = 0; i < customerSpending.length; i++) {
            System.out.print("Customer " + customerSpending[i][0] + " - Spends: ");
            int total = 0;
            for (int j = 1; j < customerSpending[i].length; j++) {
                System.out.print("Rs." + customerSpending[i][j] + " ");
                total += customerSpending[i][j];
            }
            System.out.println("| Total: Rs." + total);
        }
    }
}

public class Lab04_final {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        OneDimArray oneD = new OneDimArray();
        TwoDArray twoD = new TwoDArray();
        JaggedArray jagged = new JaggedArray();
        
        int choice;
        do {
            System.out.println("\nE-Commerce Menu:");
            System.out.println("1. Display Products");
            System.out.println("2. Apply Discount");
            System.out.println("3. Display Orders");
            System.out.println("4. Calculate Total Revenue");
            System.out.println("5. Display Customer Spending Records");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            
            switch (choice) {
                case 1:
                    oneD.displayProducts();
                    break;
                case 2:
                    System.out.print("Enter discount percentage: ");
                    int discount = sc.nextInt();
                    oneD.applyDiscount(discount);
                    break;
                case 3:
                    twoD.displayOrders();
                    break;
                case 4:
                    twoD.calculateTotalRevenue();
                    break;
                case 5:
                    jagged.displayCustomerSpending();
                    break;
                case 6:
                    System.out.println("Exiting E-Commerce App...");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 6);
        
        sc.close();
    }
}
