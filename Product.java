package ecommerce;

public class Product {
    private int id;
    private String name;
    private double price;
    private int stock;

    // Constructor
    public Product(int id, String name, double price, int stock) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    

    public void display() {
        System.out.println(id + " | " + name + " | Rs. " + price + " | Stock: " + stock);
    }

    
    public boolean purchase(int quantity) {
        if (quantity > 0 && quantity <= stock) {
            stock -= quantity;
            System.out.println("Purchased " + quantity + " " + name + "(s) for Rs. " + (price * quantity));
            return true;
        } else {
            System.out.println("Not enough stock available.");
            return false;
        }
    }

    
    public int getId() {
        return id;
    }
}
