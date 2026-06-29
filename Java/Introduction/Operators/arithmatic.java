
import java.util.Scanner;

public class arithmatic {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num1,num2;
        System.out.print("Enter first number : ");
        num1 = sc.nextInt();
        System.out.print("Enter second number : ");
        num2 = sc.nextInt();

        int add = num1 + num2;      // a = a + b --> a += b
        int sub = num1 - num2;      // a = a - b --> a -= b
        int mut = num1 * num2;      // a = a * b --> a *= b
        int div = num1 / num2;      // a = a / b --> a /= b
        int mod = num1 % num2;      // a = a % b --> a %= b

        System.out.println(num1 + " + " + num2 + " = " + add);
        System.out.println(num1 + " - " + num2 + " = " + sub);
        System.out.println(num1 + " * " + num2 + " = " + mut);
        System.out.println(num1 + " / " + num2 + " = " + div);
        System.out.println(num1 + " % " + num2 + " = " + mod);

        sc.close();

 }
}
