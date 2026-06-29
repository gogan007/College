import java.util.Scanner;

public class Calculater {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
        System.out.print("Enter 1st number : ");
        int num1 = sc.nextInt();
        System.out.print("Enter number : ");
        int num2 = sc.nextInt();
        System.out.print("choose operation [ + , - , * , / , % , ^ ] : ");
        char ch = sc.next().charAt(0);
        switch (ch) {
            case '+':
                System.out.println(num1 + " + " + num2 + " = " + (num1+num2));
                break;
                case '-':
                System.out.println(num1 + " - " + num2 + " = " + (num1-num2));
                break;
                case '*':
                System.out.println(num1 + " * " + num2 + " = " + (num1*num2));
                break;
                case '/':
                System.out.println(num1 + " / " + num2 + " = " + (num1/num2));
                break;
                case '%':
                System.out.println(num1 + " % " + num2 + " = " + (num1%num2));
                break;
                case '^':
                System.out.println(num1 + " ^ " + num2 + " = " + (Math.pow(num1,num2)));
                break;
        
            default:
            System.out.println("wrong Input");
                break;
        }
    }
}
