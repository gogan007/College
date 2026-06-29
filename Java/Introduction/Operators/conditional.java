import java.util.Scanner;

public class conditional {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num1,num2;
        System.out.print("Enter first number : ");
        num1 = sc.nextInt();
        System.out.print("Enter second number : ");
        num2 = sc.nextInt();

        boolean r1 = num1 == num2;
        boolean r2 = num1 != num2;
        boolean r3 = num1 < num2;
        boolean r4 = num1 <= num2;
        boolean r5 = num1 > num2;
        boolean r6 = num1 >= num2;


        System.out.println(num1 + " = " + num2 + " is " + r1);
        System.out.println(num1 + " != " + num2 + " is " + r2);
        System.out.println(num1 + " < " + num2 + " is " + r3);
        System.out.println(num1 + " <= " + num2 + " is " + r4);
        System.out.println(num1 + " > " + num2 + " is " + r5);
        System.out.println(num1 + " >= " + num2 + " is " + r6);

        sc.close();
 }
}
