import java.util.Scanner;

interface ProductDetails {
    void showProductDetails();
}


interface Pricing {
    static final double DISCOUNT_PERCENTAGE = 50.0;
    static final double TAX_PERCENTAGE = 18.0;
    
    void calculatePrice();
}

// Interface for customer rewards
interface CustomerRewards {
    static final double REWARD_RATE = 0.05; 

    
    void calculateRewards();
}


class ECommerceBilling implements ProductDetails, Pricing, CustomerRewards {
    String productName;
    double price, quantity, discountedPrice, finalPrice, rewardPoints;
    
    ECommerceBilling(String productName, double price, double quantity) {
        this.productName = productName;
        this.price = price;
        this.quantity = quantity;
    }
    
    
    public void showProductDetails() {
        System.out.println("Product: " + productName);
        System.out.println("Price per unit: Rs." + price);
        System.out.println("Quantity: " + quantity);
    }
    
    
    public void calculatePrice() {
        double totalCost = price * quantity;
        double discountAmount = (DISCOUNT_PERCENTAGE / 100) * totalCost;
        discountedPrice = totalCost - discountAmount;
        double taxAmount = (TAX_PERCENTAGE / 100) * discountedPrice;
        finalPrice = discountedPrice + taxAmount;
        
        System.out.println("Discount Applied (" + DISCOUNT_PERCENTAGE + "%): Rs." + discountAmount);
        System.out.println("Price after Discount: Rs." + discountedPrice);
        System.out.println("Tax Applied (" + TAX_PERCENTAGE + "%): Rs." + taxAmount);
        System.out.println("Final Price: Rs." + finalPrice);
    }
    
    
    public void calculateRewards() {
        rewardPoints = finalPrice * REWARD_RATE;
        System.out.println("Reward Points Earned: " + rewardPoints);
    }
}

public class Lab06 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter product name: ");
        String productName = sc.nextLine();
        System.out.print("Enter price per unit: ");
        double price = sc.nextDouble();
        System.out.print("Enter quantity: ");
        double quantity = sc.nextDouble();
        
        ECommerceBilling billing = new ECommerceBilling(productName, price, quantity);
        
        System.out.println("\n--- Invoice ---");
        billing.showProductDetails();
        billing.calculatePrice();
        billing.calculateRewards();
        
        sc.close();
    }
}
