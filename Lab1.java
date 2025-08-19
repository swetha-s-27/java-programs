import java.util.Scanner;

class Payment {
    String paymentID;
    double amount;
    String paymentMethod;
    String status;

    Payment(String paymentID, double amount, String paymentMethod) {
        this.paymentID = paymentID;
        this.amount = amount;
        this.paymentMethod = paymentMethod;
        this.status = "Pending"; // Default status
    }

    void processPayment() {
        if (status.equals("Pending")) {
            status = "Processed";
            System.out.println("Payment with ID " + paymentID + " has been processed.");
        } else {
            System.out.println("Payment is already " + status + ".");
        }
    }

   
 void cancelPayment() {
        if (status=="Pending") {
            status = "Cancelled";
            System.out.println("Payment with ID " + paymentID + " has been cancelled.");
        } else {
            System.out.println("Payment cannot be cancelled. Current status: " + status + ".");
        }
    }



    // Member function to display payment details
    public void displayDetails() {
        System.out.println("\nPayment Details:");
        System.out.println("Payment ID: " + paymentID);
        System.out.println("Amount: Rs. " + amount);
        System.out.println("Payment Method: " + paymentMethod);
        System.out.println("Status: " + status);
    }
}
class Lab1{

// Main class

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Accept payment details from the user
        System.out.print("Enter Payment ID: ");
        String paymentID = sc.nextLine();

        System.out.print("Enter Amount: ");
        double amount = sc.nextDouble();
	sc.nextLine();

        System.out.print("Enter Payment Method (e.g., Credit Card, PayPal, UPI): ");
        String paymentMethod = sc.nextLine();

        // Create Payment object with user input
        Payment p = new Payment(paymentID, amount, paymentMethod);

        // Display initial payment details
        p.displayDetails();

        // Allow user to perform actions on the payment
        while (true) {
            System.out.println("\nChoose an action:");
            System.out.println("1. Process Payment");
            System.out.println("2. Cancel Payment");
            System.out.println("3. Display Payment Details");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            int ch= sc.nextInt();

            switch (ch) {
                case 1:
                    p.processPayment();
                    break;
                case 2:
                    p.cancelPayment();
                    break;
                case 3:
                    p.displayDetails();
                    break;
                case 4:
                    System.out.println("Exiting... Thank you!");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}


