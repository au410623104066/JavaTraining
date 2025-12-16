import java.util.Scanner;

public class movezeros {
    public static void main(String[] args) {
        try(Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter the number of elements: ");
            int n = sc.nextInt();
            
            int[] arr = new int[n];
            System.out.print("Enter the elements: ");
            for(int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }
            
            // Move all zeros to the end
            int index = 0;
            for(int i = 0; i < n; i++) {
                if(arr[i] != 0) {
                    arr[index++] = arr[i];
                }
            }
            
            // Fill the rest with zeros
            while(index < n) {
                arr[index++] = 0;
            }
            
            // Print the array
            System.out.print("Array after moving zeros to end: ");
            for(int num : arr) {
                System.out.print(num + " ");
            }
            System.out.println();
        }
    }
}
