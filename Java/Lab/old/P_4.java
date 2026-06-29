import java.util.Scanner;

class P_4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter height In Inches: ");
        double height_Inches = sc.nextDouble();

        System.out.print("Enter weight In pound: ");
        double weight_Pound = sc.nextDouble();


        double height_Meter = height_Inches * 0.0254;
        double weight_KG = weight_Pound * 0.45359237;

        double BMI = weight_KG / (height_Meter * height_Meter);
        System.out.println("The BMI of user is :" + BMI);

        sc.close();

     }
}
