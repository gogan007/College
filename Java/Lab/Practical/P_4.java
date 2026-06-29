import java.util.Scanner;

public class P_4 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        double height_Inches,weight_Pound;
        
        System.out.print("Enter height In Inches: ");
        height_Inches = s.nextDouble();

        System.out.print("Enter weight In pound: ");
        weight_Pound = s.nextDouble();

        double height_Meter = height_Inches * 0.0254;
        double weight_KG = weight_Pound * 0.45359237;

        double BMI = weight_KG / (height_Meter * height_Meter);
        System.out.println("The BMI of user is :" + BMI);
    }
}
