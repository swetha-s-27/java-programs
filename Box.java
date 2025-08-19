import java.util.Scanner;

class Box {
  
    double length;
    double width;
    double height;

    Box(double l, double w, double h) {
        length = l;
        width = w;
        height = h;
    }


    double calculateVolume() {
        return length * width * height;
    }
}

public class BoxVolume {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);


        System.out.print("Enter the length of the box: ");
        double length = sc.nextDouble();

        System.out.print("Enter the width of the box: ");
        double width = sc.nextDouble();

        System.out.print("Enter the height of the box: ");
        double height = sc.nextDouble();

        Box b = new Box(length, width, height);


        double volume = b.calculateVolume();
        System.out.println("The volume of the box is: " + volume);


        sc.close();
    }
}
