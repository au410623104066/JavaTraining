import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class divisor {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            long n = readLong(sc, "Enter an integer: ");

            if (n == 0) {
                System.out.println("Every non-zero integer divides 0 (infinite divisors). This program lists divisors for non-zero integers only.");
                return;
            }

            long m = Math.abs(n);
            List<Long> small = new ArrayList<>();
            List<Long> large = new ArrayList<>();

            for (long i = 1; i * i <= m; i++) {
                if (m % i == 0) {
                    small.add(i);
                    long pair = m / i;
                    if (pair != i) {
                        large.add(pair);
                    }
                }
            }

            Collections.sort(large);

            List<Long> divisors = new ArrayList<>();
            divisors.addAll(small);
            // large is sorted ascending; append in ascending order
            divisors.addAll(large);

            System.out.println();
            System.out.println("Divisors of " + n + " (positive):");
            for (Long d : divisors) {
                System.out.print(d + " ");
            }
            System.out.println();
            System.out.println("Count: " + divisors.size());

            if (n < 0) {
                System.out.println("Note: negative divisors also exist (the negatives of the positive divisors). Example: -" + divisors.get(0) + ", -" + divisors.get(divisors.size()-1) + " ...");
            }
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
}
