import java.util.Scanner;

class TwoDArray {
    void displayX() {
        char[][] arr = new char[20][70];
        for (int i = 0; i < 20; i++) {
            for (int j = 0; j < 70; j++) {
                arr[i][j] = 'X';
            }
        }
        for (int i = 0; i < 20; i++) {
            for (int j = 0; j < 70; j++) {
                System.out.print(arr[i][j]);
            }
            System.out.println();
        }
    }
}

class Matrix {
    boolean isOrthogonal(int[][] mat, int size) {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                int sum = 0;
                for (int k = 0; k < size; k++) {
                    sum += mat[i][k] * mat[j][k];
                }
                if ((i == j && sum != 1) || (i != j && sum != 0)) {
                    return false;
                }
            }
        }
        return true;
    }
}

public class Lab04_2 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        TwoDArray obj = new TwoDArray();
        Matrix obj1 = new Matrix();       
        int ch;
        do {
            System.out.println("\nMenu:\n1. Display X Matrix\n2. Check Orthogonal Matrix\n3. Exit");
            System.out.print("Enter your choice: ");
            ch = sc.nextInt();
            
            switch (ch) {
                case 1:
                    obj.displayX();
                    break;
                case 2:
		 System.out.println("Enter size of square matrix:");
        	int size = sc.nextInt();
        	int[][] mat = new int[size][size];
                System.out.println("Enter matrix elements:");
        	for (int i = 0; i < size; i++) {
            	for (int j = 0; j < size; j++) {
                mat[i][j] = sc.nextInt();
            }
        }
                    if (obj1.isOrthogonal(mat, size)) {
                        System.out.println("The matrix is orthogonal.");
                    } else {
                        System.out.println("The matrix is not orthogonal.");
                    }
                    break;
                case 3:
                    System.out.println("Exiting program...");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (ch != 3);
        
        sc.close();
    }
}
