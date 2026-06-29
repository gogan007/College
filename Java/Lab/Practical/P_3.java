import java.util.Scanner;

public class P_3 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        
        System.out.print("Enter length in meters: ");
        double meter = s.nextDouble();

        double feet = meter * 3.28084;

        System.out.println(meter + " meters is equal to " + feet + " feet.");

        s.close();

    }
}
