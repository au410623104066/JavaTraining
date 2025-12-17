import java.util.Scanner;

public class CountVowels {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        int count = 0;  // declare and initialize the counter

        for (int i = 0; i < s.length(); i++) {
            char ch = Character.toLowerCase(s.charAt(i)); // handle uppercase too
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                count++;
            }
        }

        System.out.println(count);
    }
}