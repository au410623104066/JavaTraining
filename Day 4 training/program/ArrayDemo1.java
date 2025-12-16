import java.util.Scanner;

public class ArrayDemo1 {
    public static void main(String[] args) {
        int[][] a={
            {1,2,3},
            {4,5,},
            {6,7,8,9}
        };  
    for(int[] row : a)
    {
        for(int num : row)
        {
            System.out.print(num + " ");
        }
        System.out.println();
    }
      int[][] arr= new int[3][4];
      arr[0] = new int[4];
        arr[1] = new int[2];
        arr[2] = new int[5];
    try(Scanner sc = new Scanner(System.in))
    {
        for(int[] row : arr)
        {
            for(int j=0; j<row.length; j++)
            {
                row[j] = sc.nextInt();
            }
        }
    }
for(int[] row : arr)
{
    for(int num : row)
    {
        System.out.print(num + " ");
    }
    System.out.println();
}
    }
}