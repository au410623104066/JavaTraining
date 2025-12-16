import java.util.Scanner;

public class sumdigits {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            long num = readLong(sc, "Enter a number: ");
            
            long sum = sumOfDigits(Math.abs(num));
            
            System.out.println("Sum of digits of " + num + " is: " + sum);
        }
    }

    private static long readLong(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = sc.nextLine().trim();
            try {
                return Long.parseLong(line);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid integer.");
            }
        }
    }

    private static long sumOfDigits(long num) {
        long sum = 0;
        while (num > 0) {
            sum += num % 10;
            num /= 10;
        }
        return sum;
    }
}
