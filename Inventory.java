package ecommerce;

public class Inventory {
    private Product[] products;
    private int count;

    // Constructor
    public Inventory(int size) {
        products = new Product[size];
        count = 0;
    }

   

    public void addProduct(Product product) {
        if (count < products.length) {
            products[count] = product;
            count++;
        } else {
            System.out.println("Inventory is full!");
        }
    }

    

    public void displayInventory() {
        System.out.println("\nAvailable Products:");
        for (int i = 0; i < count; i++) {
            products[i].display();
        }
    }

    
    public Product findProduct(int id) {
        for (int i = 0; i < count; i++) {
            if (products[i].getId() == id) {
                return products[i];
            }
        }
        return null;
    }
}
