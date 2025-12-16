public class fibanocci {
	public static void main(String[] args) {
		// Swap examples
		int a = 5, b = 10;
		System.out.println("Before swap: a=" + a + ", b=" + b);

		// Using a third variable
		int temp = a;
		a = b;
		b = temp;
		System.out.println("After swap (with third variable): a=" + a + ", b=" + b);

		// Reset values
		a = 5; b = 10;

		// Without using a third variable (arithmetic)
		a = a + b; // a = 15
		b = a - b; // b = 5
		a = a - b; // a = 10
		System.out.println("After swap (without third variable, arithmetic): a=" + a + ", b=" + b);

		// Reset values
		a = 5; b = 10;

		// Without using a third variable (bitwise XOR)
		a = a ^ b;
		b = a ^ b;
		a = a ^ b;
		System.out.println("After swap (without third variable, XOR): a=" + a + ", b=" + b);

		// Fibonacci examples
		int n = 10;
		System.out.println("\nFirst " + n + " Fibonacci numbers (iterative):");
		for (int i = 0; i < n; i++) {
			System.out.print(fibIterative(i) + (i < n-1 ? ", " : "\n"));
		}

		int pos = 9; // 0-based index: position 9 -> 10th number
		System.out.println("Fibonacci at position " + pos + " (recursive): " + fibRecursive(pos));
		System.out.println("Fibonacci at position " + pos + " (iterative): " + fibIterative(pos));
	}

	public static int fibRecursive(int n) {
		if (n <= 1) return n;
		return fibRecursive(n - 1) + fibRecursive(n - 2);
	}

	public static int fibIterative(int n) {
		if (n <= 1) return n;
		int x = 0, y = 1;
		for (int i = 2; i <= n; i++) {
			int z = x + y;
			x = y;
			y = z;
		}
		return y;
	}
}
