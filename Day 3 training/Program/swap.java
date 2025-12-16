import java.util.Scanner;
 
public class swap {

    public static void main(String[] args) {
    int a = 20, b = 30, temp;
    System.out.println(a + " " + b);
     
    temp = a;
        a = b;
          b = temp;
        System.out.println(a + " " + b);

        a=a+b;
        b=a-b;
        a=a-b;
        System.out.println(a + " " + b);
        
        a=a*b;
        b=a/b;
        a=a/b;
        System.out.println(a + " " + b);
        System.out.println(a + " " + b);
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Enter first number:");
            int num1 = sc.nextInt();
            System.out.println("Enter second number:");
            int num2 = sc.nextInt();
            num1 = num1 + num2;
            num2 = num1 - num2;
            num1 = num1 - num2;
            System.out.println("After swapping:");
            System.out.println("First number: " + num1);
            System.out.println("Second number: " + num2);
        }
    }
}