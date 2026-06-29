import java.util.Scanner;

public class P_8 {
    public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
        System.out.print("Enter an integer : ");
        int num = s.nextInt();

        int divisor = 2;
        while (num > 1) {
            if (num % divisor == 0) {
                System.out.print(divisor);
                num = num / divisor;
                if (num > 1) {
                    System.out.print(",");
                }
            } else {
                divisor++;
            }
        }
        System.out.println();
    }
}
