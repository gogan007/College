import java.util.Scanner;
class Short_hand {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
        int num1,num2;
        System.out.print("Enter first number : ");
        num1 = sc.nextInt();
        System.out.print("Enter second number : ");
        num2 = sc.nextInt();

        num1 += num2;
        System.out.println(num1);
        num1 += num2;
        System.out.println(num1);
        num1 += num2;
        System.out.println(num1);

        sc.close();
    }
}
 
