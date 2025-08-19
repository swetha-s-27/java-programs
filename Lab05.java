import java.util.Scanner;

// Abstract class representing a general e-commerce operation
abstract class ECommerceOperation {
    abstract void performOperation();
}

// Parent class for basic e-commerce calculations
class ECommerceCalculations extends ECommerceOperation {
    String[] products;
    double[] prices, quantities;
    
    ECommerceCalculations(String[] products, double[] prices, double[] quantities) {
        this.products = products;
        this.prices = prices;
        this.quantities = quantities;
    }
    
    @Override
    void performOperation() {
        System.out.println("\nBilling Details:");
        for (int i = 0; i < products.length; i++) {
            double totalCost = prices[i] * quantities[i];
            System.out.println(products[i] + " - Total Cost: Rs." + totalCost);
        }
    }
}

// Child class handling discount calculations
class DiscountCalculation extends ECommerceCalculations {
    final double DISCOUNT_PERCENTAGE = 50.0; // Flat 50% discount
    
    DiscountCalculation(String[] products, double[] prices, double[] quantities) {
        super(products, prices, quantities);
    }
    
    @Override
    void performOperation() {
        super.performOperation();
        System.out.println("\nApplying Flat 50% Discount:");
        for (int i = 0; i < products.length; i++) {
            double discountAmount = (DISCOUNT_PERCENTAGE / 100) * (prices[i] * quantities[i]);
            System.out.println(products[i] + " - Discount Applied: Rs." + discountAmount);
        }
    }
}

// Child class handling tax calculations
class TaxCalculation extends DiscountCalculation {
    double[] taxes;
    
    TaxCalculation(String[] products, double[] prices, double[] quantities, double[] taxes) {
        super(products, prices, quantities);
        this.taxes = taxes;
    }
    
    @Override
    void performOperation() {
        super.performOperation();
        System.out.println("\nCalculating Final Prices:");
        for (int i = 0; i < products.length; i++) {
            double costAfterDiscount = (prices[i] * quantities[i]) - ((DISCOUNT_PERCENTAGE / 100) * (prices[i] * quantities[i]));
            double taxAmount = (taxes[i] / 100) * costAfterDiscount;
            double finalPrice = costAfterDiscount + taxAmount;
            
            System.out.println(products[i] + " - Final Price: Rs." + finalPrice);
        }
    }
}

public class Lab05 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter number of products: ");
        int n = sc.nextInt();
        
        String[] products = new String[n];
        double[] prices = new double[n];
        double[] quantities = new double[n];
        double[] taxes = new double[n];
        
        for (int i = 0; i < n; i++) {
            sc.nextLine(); // consume newline
            System.out.print("Enter product name: ");
            products[i] = sc.nextLine();
            System.out.print("Enter price of " + products[i] + ": ");
            prices[i] = sc.nextDouble();
            System.out.print("Enter quantity of " + products[i] + ": ");
            quantities[i] = sc.nextDouble();
            System.out.print("Enter tax percentage for " + products[i] + ": ");
            taxes[i] = sc.nextDouble();
        }
        
        TaxCalculation calculation = new TaxCalculation(products, prices, quantities, taxes);
        calculation.performOperation();
        
        sc.close();
    }
}
