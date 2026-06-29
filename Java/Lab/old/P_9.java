import java.util.Scanner;



public class P_9 {
    public static int gcd(int a, int b) {
    if (b == 0)
        return a;
    return gcd(b, a % b);
}
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number a and b : ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int GCD = gcd(a,b);
        System.out.println("GCD of " + a + " and " + b + " is " + GCD);
        sc.close();
    }
}