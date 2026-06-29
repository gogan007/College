import java.util.Scanner;

public class BinaryToDecimal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int binary = sc.nextInt();
        int dec=0;
         for (int i=0;binary>0;i++)
         {
           dec += (int)((binary%10) * Math.pow(2,i));
           binary = binary / 10;
          
         }
         System.out.println("Decimal number is = " + dec);
         sc.close();
    }
}
