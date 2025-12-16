public class Armstrong {
    public static void main(String[] args) {
        int[] tests = {153, 370, 371, 9474, 9475};
        for (int n : tests) {
            System.out.println(n + " is " + (isArmstrong(n) ? "" : "not ") + "an Armstrong number");
        }

        if (args.length > 0) {
            try {
                int x = Integer.parseInt(args[0]);
                System.out.println(x + " -> " + (isArmstrong(x) ? "Armstrong" : "Not Armstrong"));
            } catch (NumberFormatException e) {
                System.err.println("Please pass a valid integer as argument.");
            }
        }
    }

    public static boolean isArmstrong(int n) {
        int original = n;
        int digits = String.valueOf(Math.abs(n)).length();
        int sum = 0;
        while (n != 0) {
            int d = Math.abs(n % 10);
            sum += (int) Math.pow(d, digits);
            n /= 10;
        }
        return sum == original;
    }
}