import java. util. Scanner;
class Order{
    String orderId;
    String productName;
    int qty;
    double unitPrice;
    double total;

//paremetrized constructor
Order(String orderId,String productName,int qty,double unitPrice){
    this.orderId=orderId;
    this.productName=productName;
    this.qty=qty;
    this.unitPrice=unitPrice;
}
//default constructor for constructor overloading
Order(){
    this.orderId="000";
    this.productName="Complementary Product-Free 1 Kg Sugar";
    this.qty=1;
    this.unitPrice=0;
}
//method overloading
public double calTotal(){
    total= qty*unitPrice;
    return total;
}
public double calTotal(double discount,double tax){
    total= qty*unitPrice;
    double discTotal=total-(total*(discount/100));
    double taxAmount = (discTotal * tax) / 100;
    return discTotal + taxAmount;
}
public void displayOrderDetails() {
    System.out.println("\nOrder Details:");
    System.out.println("Order ID: " + orderId);
    System.out.println("Product Name: " + productName);
    System.out.println("Quantity: " + qty);
    System.out.println("Price Per Unit: Rs." + unitPrice);
    System.out.println("Total Price (Without Discount/Tax): " + calTotal());
}
}
public class Lab02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Accept order details from the user
        System.out.print("Enter Order ID: ");
        String orderId = sc.nextLine();

        System.out.print("Enter Product Name: ");
        String productName = sc.nextLine();

        System.out.print("Enter Quantity: ");
        int qty = sc.nextInt();

        System.out.print("Enter Price Per Unit: ");
        double unitPrice= sc.nextDouble();

        // Creating objects using constructor overloading
        Order obj1 = new Order(orderId, productName, qty, unitPrice); 
        Order obj2 = new Order(); 

        // Displaying order details
        System.out.println("\n--- Order Details---");
        obj1.displayOrderDetails();
        obj2.displayOrderDetails();

        // Demonstrating method overloading
        System.out.print("\nEnter Discount Value: ");
        double discount = sc.nextDouble();

        System.out.print("Enter Tax Percentage: ");
        double tax = sc.nextDouble();

        // Display total prices using overloaded methods
        System.out.println("\nTotal Price without Discount: Rs. " + obj1.calTotal());
        System.out.println("Total Price with Discount & Tax: Rs. " + obj1.calTotal(discount, tax));

        sc.close();
    }
}