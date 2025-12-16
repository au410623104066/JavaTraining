import java.util.Scanner;

public class printtable {
	public static void main(String[] args) {
		try (Scanner sc = new Scanner(System.in)) {
			int num = readInt(sc, "Enter number to print table for: ");

			System.out.print("Enter limit (how many multiples, default 10): ");
			String limitStr = sc.nextLine().trim();
			int limit;
			if (limitStr.isEmpty()) {
				limit = 10;
			} else {
				try {
					limit = Integer.parseInt(limitStr);
					if (limit <= 0) {
						System.out.println("Limit must be a positive integer. Using default 10.");
						limit = 10;
					}
				} catch (NumberFormatException e) {
					System.out.println("Invalid limit. Using default 10.");
					limit = 10;
				}
			}

			System.out.println();
			System.out.println("Table of " + num + ":");
			for (int i = 1; i <= limit; i++) {
				System.out.printf("%d x %d = %d%n", num, i, num * i);
			}
		}
	}

	private static int readInt(Scanner sc, String prompt) {
		while (true) {
			System.out.print(prompt);
			String line = sc.nextLine().trim();
			try {
				return Integer.parseInt(line);
			} catch (NumberFormatException e) {
				System.out.println("Invalid input. Please enter an integer.");
			}
		}
	}
}
