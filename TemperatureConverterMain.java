import java.util.Scanner;

class TemperatureConverter {

    public double celsiusToFahrenheit(double cel) {
        return (cel * 9/5) + 32;
    }

    // Method to convert Fahrenheit to Celsius
    public double fahrenheitToCelsius(double fah) {
        return (fah - 32) * 5/9;
    }
}
class TemperatureConverterMain
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TemperatureConverter obj = new TemperatureConverter();

        while (true) {
            System.out.println("\nTemperature Conversion Menu");
            System.out.println("1. Convert Celsius to Fahrenheit");
            System.out.println("2. Convert Fahrenheit to Celsius");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            int ch = sc.nextInt();

            switch (ch) {
                case 1:{
                    System.out.print("Enter temperature in Celsius: ");
                    double cel = sc.nextDouble();
                    double fah = obj.celsiusToFahrenheit(cel);
                    System.out.println(cel + " degrees Celsius is equal to " + fah + " degrees Fahrenheit.");}
                    break;

                case 2:{
                    System.out.print("Enter temperature in Fahrenheit: ");
                    double fah = sc.nextDouble();
                    double cel = obj.fahrenheitToCelsius(fah);
                    System.out.println(fah + " degrees Fahrenheit is equal to " + cel + " degrees Celsius.");}
                    break;

                case 3:{
                    System.out.println("Exiting the program. Goodbye!");
			sc.close();}
                    break;

                default:
                    System.out.println("Invalid choice. Please select a valid option.");
            }
        }
    }
}
