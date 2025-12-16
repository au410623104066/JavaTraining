public class Lcm {
    public static void main(String[] args) {
        int a=16,b=30;
        int l=a*b;
        while(b!=0)
        {
            int temp=a;
            a=b;
            b=temp%b;

        }
        System.out.println("gcd ="+a);
        System.out.println("lcm ="+l/a);
    }

}