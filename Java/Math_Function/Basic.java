import java.util.Scanner;
class Basic{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter num1 = ");
        double num1 = sc.nextDouble();
        System.out.print("Enter num2 = ");
        double num2 = sc.nextDouble();

        System.out.println("Minimum of "+num1 + " and " + num2 +" = "+ Math.min(num1, num2));
        System.out.println("Maximum of "+num1 + " and " + num2 +" = " + Math.max(num1, num2));
        System.out.println("Absolute value of " + num1 + " = " + Math.abs(num1));
        System.out.println("Squre root of "  + num1 + " = " + Math.sqrt(num1));
        System.out.println("Cube root of " + num1 + " = " + Math.cbrt(num1));
        System.out.println("Round of value of " + num1 + " = " + Math.round(num1));
        System.out.println("Random number = " + Math.random()); // Range [0,1)

        sc.close();
    }
}