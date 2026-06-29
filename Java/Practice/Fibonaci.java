import java.util.Scanner;

public class Fibonaci {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int num = sc.nextInt();
        int fibo = 0;
        int num1 = 0;
        int num2 = 1;
        System.out.print("fibonaci series is\n" + num1 + "," + num2);
        for (int i=0;i<num-2;i++)
        {
            fibo = num1 + num2;
            num1 = num2;
            num2 = fibo;
            System.out.print("," + fibo);
        }
        sc.close();
    }
}
