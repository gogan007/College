import java.util.Scanner;

public class Armstrong {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int num = sc.nextInt();
        int num1 = num;
        int num2 = num;
        
        int count = 0;
       
        while (num>0) {
            num = num / 10;
            count ++;
            
        } 
        int sum = 0;
        while (num1>0) {
            int rem = num1 % 10;
            num1 = num1 / 10;
            sum = sum + (int)Math.pow(rem, count);
        }
        System.out.println("num = " + num2);
        System.out.println("sum of power of digit  = " + sum);
        if (num2==sum)
        System.out.println(num2 + " is a Armstrong number.");
        else{
            System.out.println(num2 + " is not a Armstrong number.");
        }
        sc.close();
    }
}
