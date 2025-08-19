import java.util.Scanner;

class ControlStructures  {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.print("Enter Product Name: ");
            String prodName = sc.nextLine();

            System.out.print("Enter Quantity: ");
            int qty = sc.nextInt();

            System.out.print("Enter Price Per Unit: ");
            double unitPrice = sc.nextDouble();
            sc.nextLine(); 

            double total = qty * unitPrice;

            
            String orderStatus;
            if (total > 1000) {
                orderStatus = "Approved";
            } else {
                orderStatus = "Pending Approval";
            }

            // Display order summary
            System.out.println("\n--- Order Summary ---");
            System.out.println("Product: " + prodName);
            System.out.println("Quantity: " + qty);
            System.out.println("Total Price: Rs. " + total);
            System.out.println("Order Status: " + orderStatus);

            System.out.println("\nDo you want to place another order? (Enter 1 for Yes, 0 for No): ");
            int ch = sc.nextInt();
            sc.nextLine();

        
            if (ch == 0) {
                break;
            }
        }

        System.out.println("\nThank you for shopping with us!");
        sc.close();
    }
}
