import java.util.Scanner;

public class Digit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int num = sc.nextInt();
        int count = 0;
        int sum = 0;
        // for (int i=0;num>0;i++)
        // {
        //   // num = num % 10;
        //   System.out.println(num%10);
        //    num = num / 10;
        //    count ++;
           
        // }
        while (num>0)
        {
            System.out.println(num%10);
            sum = sum + num%10;
            num = num / 10;
            count ++;
            
        }
        System.out.println("you Entered " + count + " number." );
        System.out.println("Sum of all " + count + " digit is = " + sum);
        sc.close();

    }
}
