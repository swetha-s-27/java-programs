import ecommerce.Product; 
import ecommerce.Inventory;
import java.util.Scanner;

public class Lab07 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Inventory inventory = new Inventory(5);

        // Add products
        inventory.addProduct(new Product(101, "Laptop", 58000, 5));
        inventory.addProduct(new Product(102, "Phone", 25000, 10));
        inventory.addProduct(new Product(103, "Headphones", 900, 20));

        // Display inventory
        inventory.displayInventory();

        // User selects a product
        System.out.print("\nEnter Product ID to buy: ");
        int id = sc.nextInt();

        Product selectedProduct = inventory.findProduct(id);

        if (selectedProduct != null) {
            System.out.print("Enter quantity: ");
            int quantity = sc.nextInt();
            selectedProduct.purchase(quantity);
        } else {
            System.out.println("Product not found.");
        }

        // Display updated inventory
        inventory.displayInventory();

        sc.close();
    }
}
