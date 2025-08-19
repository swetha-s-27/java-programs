import java.util.Scanner;
class OneDimArr{
    int temp=0;
    int[] arr=new int[10];
    OneDimArr(int[] arr){
        this.arr=arr;
    }
    void sortArr(){
        for (int i=0;i<9;i++){
        for(int j=0;j<9-i;j++){
        if (arr[j]>arr[j+1]){
            temp=arr[j];
            arr[j]=arr[j+1];
            arr[j+1]=temp;
        }
    }
}
    System.out.println("Sorted array:");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
}
void checkEven(){
    System.out.println("The even numbers are:");
    for (int i=0;i<10;i++){
    if (arr[i]%2==0){
        System.out.println(arr[i]);
    }
}
}
}
class Lab04_1 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[10];
        
        System.out.println("Enter 10 integers:");
        for (int i = 0; i < 10; i++) {
            arr[i] = sc.nextInt();
        }
        OneDimArr obj = new OneDimArr(arr);
        
        int ch;
        do {
            System.out.println("\nMenu:\n1. Sort Array\n2. Display Even Numbers\n3. Exit");
            System.out.print("Enter your choice: ");
            ch = sc.nextInt();
            
            switch (ch) {
                case 1:
                obj.sortArr();
                break;
                case 2:
                obj.checkEven();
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

