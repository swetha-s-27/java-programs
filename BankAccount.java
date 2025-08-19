import java.util.Scanner;

class BankAccount {
    String accountNumber;
    String accountHolderName;
    double balance;

     void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: " + amount);
        } else {
            System.out.println("Deposit amount must be positive.");
        }
    }

    void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        } else if (amount > balance) {
            System.out.println("Insufficient balance.");
        } else {
            System.out.println("Withdrawal amount must be positive.");
        }
    }

 
    public void displayAccountInfo() {
        System.out.println("Account Information:");
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder Name: " + accountHolderName);
        System.out.println("Balance: " + balance);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BankAccount a = new BankAccount();

        System.out.print("Enter account number: ");
        a.accountNumber = sc.next();

        System.out.print("Enter account holder name: ");
        a.accountHolderName = sc.next();

        System.out.print("Enter initial balance: ");
        a.balance = sc.nextDouble();

        a.displayAccountInfo();


        System.out.print("Enter amount to deposit: ");
        double depositAmount = sc.nextDouble();
        a.deposit(depositAmount);

        System.out.print("Enter amount to withdraw: ");
        double withdrawAmount = sc.nextDouble();
        a.withdraw(withdrawAmount);

        a.displayAccountInfo();

        sc.close();
    }
}
