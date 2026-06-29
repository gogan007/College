import java.util.Scanner;

public class Prime1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int num = sc.nextInt();
        sc.close();
        int i;
        for (i=2;i<num;i++)
        {
            if (num%i==0)
            {
                System.out.println(num + " is not a prime number.");
                break;
            }
        }
        if (num==i)
        System.out.println(num + " is a prime number.");
        
         
    }
}
