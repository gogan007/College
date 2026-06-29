import java.util.Scanner;

public class Make_Table {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
        System.out.print("Which table ypu want to print :");
        int n = sc.nextInt();
        for (int i = 1;i<=10;i++)
        {
            System.out.println(n + " * " + i + " = " + i*n );
        }
        sc.close();
    }
}
