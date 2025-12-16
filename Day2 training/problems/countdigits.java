import java.util.Scanner;

public class countdigits {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            long num = readLong(sc, "Enter a number: ");
            int count = countOfDigits(Math.abs(num));
            System.out.println("Number of digits in " + num + " is: " + count);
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

    private static int countOfDigits(long num) {
        if (num == 0) return 1;
        int count = 0;
        while (num > 0) {
            count++;
            num /= 10;
        }
        return count;
    }
}