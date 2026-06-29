import java.util.Scanner;

class Switch {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your mark (0-100) : ");
        int mark = sc.nextInt();
        switch (mark/10) {
            case 10:
            case 9:
            System.out.println("Excelent");
            break;

            case 8:
            case 7:
            case 6:
            System.out.println("Good");
            break;

            case 5:
            case 4:
            case 3:
            System.out.println("Just pass");
            break;
        
            case 2:
            case 1:
            case 0:
            System.out.println("Failed");
            break;
         
            default:
            System.out.println("Wrong Input");
                break;
        }
        
    }
}
