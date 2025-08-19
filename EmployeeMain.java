import java.util.Scanner;
class Employee {
    String name;
    int id;
    double salary;

     double calculateAnnualSalary() {
        return salary * 12;
    }

     void increaseSalary(double percentage) {
        if (percentage > 0) {
            salary += salary * (percentage / 100);
        } else {
            System.out.println("Percentage increase must be positive.");
        }
    }

     void displayEmployeeInfo() {
        System.out.println("Employee Information:");
        System.out.println("Name: " + name);
        System.out.println("ID: " + id);
        System.out.println("Salary: " + salary);
    }
}
class EmployeeMain{

    public static void main(String[] args) {
        // Creating an Employee object
        Employee emp = new Employee();
        Scanner sc=new Scanner(System.in);		
		System.out.println("Enter employee name");
		String a=sc.next();
		System.out.println("Enter employee ID");
		int b=sc.nextInt();
		System.out.println("Enter employee salary");
        	double c=sc.nextDouble();
        System.out.println("Enter salary increment % ");
        	double p=sc.nextDouble();

        // Assigning values to the object's attributes
        emp.name = a;
        emp.id = b;
        emp.salary = c;

        // Displaying initial employee information
        emp.displayEmployeeInfo();

        // Calculating and displaying the annual salary
        System.out.println("Annual Salary: " + emp.calculateAnnualSalary());

        // Increasing salary by 10%
        emp.increaseSalary(p);

        // Displaying updated employee information
        emp.displayEmployeeInfo();
    }
}
