import java.util.Scanner;
public class Digit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number : ");
        int num = sc.nextInt();
        for (int i=2;i<=10;i++)
        {
            num = num / 10;
            if(num/10==0)
           {
            System.out.println("You Entered " + i + " digit number");
            break;
           }
        }
        sc.close();
        
    }
}
