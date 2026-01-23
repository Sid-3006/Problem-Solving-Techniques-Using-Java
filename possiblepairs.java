import java.util.Scanner;
public class possiblepairs{
    public static void main(String args[]){
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter the Size of the array:");
        int n = scan.nextInt();

        int arr[] = new int[n];

        System.out.println("Enter the elements int the array:");
        for(int i = 0; i<n; i++){
            arr[i] = scan.nextInt();
        }
        System.out.println("All possible pairs:");
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                System.out.println("(" + arr[i] + ", " + arr[j] + ")");
            }
        }
    }
}