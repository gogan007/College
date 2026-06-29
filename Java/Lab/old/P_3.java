import java.util.Scanner;
class P_3 {
    public static void main(String[] args) {
        double meter;
        System.out.print("Enter value of Meter : ");
        Scanner s = new Scanner (System.in);
        meter = s.nextDouble();
        double feet;
        feet = 3.28085 * meter;
        System.out.println(meter + " meter to " + feet + " feet");

        s.close();

    }
    
}
