 
import java.util.Scanner;

public class Even {
    public static void main(String[] args) {
        
     Scanner sc = new Scanner(System.in);
        System.out.print("Enter number : ");
        int num = sc.nextInt();

        boolean check = (num%2==0) ? true : false;
        System.out.println("Is even : "+ check);

}
}
