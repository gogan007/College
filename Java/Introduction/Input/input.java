import java.util.Scanner;
class input {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter your INT value : ");
        int i = sc.nextInt();
        System.out.println("you Entered value : " + i);

        System.out.print("Enter your FLOAT value : ");
        float fl = sc.nextFloat();
        System.out.println("you Entered value : " + fl);

        System.out.print("Enter your FLOAT value : ");
        double d1 = sc.nextDouble();
        System.out.println("you Entered value : " + d1);

        System.out.print("Enter your CHARTER value : ");
        char ch = sc.next().charAt(0);
        System.out.println("you Entered value : " + ch);

        System.out.print("Enter your TEXT value : ");
        String st = sc.next();
        System.out.println("you Entered value : " + st);

        System.out.print("Enter your TEXT value : ");
        String s = sc.nextLine();
        System.out.println("you Entered value : " + s);

    }
    
}
