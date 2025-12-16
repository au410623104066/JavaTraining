public class Reverse {

    public static void main(String[] args) {
        int number = 1630;
        int reversed = 0;
        System.out.println("Original number: " + number);

        while (number != 0) {
            int digit = number % 10;
            reversed = reversed * 10 + digit;
            number /= 10;
        }

        System.out.println("Reversed number: " + reversed);
    }
}