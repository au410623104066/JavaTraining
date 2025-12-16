import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class Frequency {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter number of elements: ");
		int n = sc.nextInt();
		int[] arr = new int[n];
		System.out.println("Enter elements:");
		for (int i = 0; i < n; i++) {
			arr[i] = sc.nextInt();
		}

		LinkedHashMap<Integer, Integer> freq = new LinkedHashMap<>();
		for (int v : arr) {
			freq.put(v, freq.getOrDefault(v, 0) + 1);
		}

		System.out.println("Frequencies:");
		for (Map.Entry<Integer, Integer> e : freq.entrySet()) {
			System.out.println(e.getKey() + " occurs " + e.getValue() + " time" + (e.getValue() > 1 ? "s" : ""));
		}

		sc.close();
	}
}