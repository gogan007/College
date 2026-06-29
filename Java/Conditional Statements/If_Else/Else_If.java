import java.util.Scanner;
public class Else_If {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("how many money you have ? ");
        int money = sc.nextInt();
        if (money>=5000)
        {
            System.out.println("Party at 5* hotel");
        }
        else if(money>=3000)
        {
            System.out.println("Party at normal hotel");
        }
        else if (money>=100) 
        {
            System.out.println("Dinner at Anil bhai's PG");
        }
        else
        {
            System.out.println("No party or Dinner ");
        }

    }
}
