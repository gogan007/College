import java.util.Scanner;

public class P_9 {
    public static int gcd(int a, int b) {
    if (b == 0)
        return a;
    return gcd(b, a % b);
}
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter value of a : ");
        int a = s.nextInt();
        System.out.print("Enter value of b : ");
        int b = s.nextInt();
        int Gcd = gcd(a,b);
        System.out.println("GCD of " + a + " and " + b + " is " + Gcd);
    }
}
