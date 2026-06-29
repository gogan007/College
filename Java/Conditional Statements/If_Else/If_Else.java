import java.util.Scanner;
class If_Else {
    public static void main(String[] args) {
        System.out.print("Enter True or Flase : ");
        Scanner sc = new Scanner(System.in);
        boolean bl = sc.nextBoolean();
        if (bl)
        {
            System.out.println("If is excuted");
        }
        else
        {
            System.out.println("Else is excuted");
        }
    }
}