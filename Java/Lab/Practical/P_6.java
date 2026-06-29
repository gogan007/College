import java.util.Scanner;

public class P_6 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter a Charter (in small letter) : ");
        char c = s.next().charAt(0);
        if (c=='a' || c=='e' || c=='i' || c=='o' || c=='u' 
        || c=='A' || c=='E' || c=='I' || c=='O' || c=='U')
        System.out.println(c + " is Vowel.");
         
        else if((c>97 && c<=122) || (c>65 && c<=90))
        System.out.println(c + " is Contant.");

        else 
        System.out.println(c + " is not Vowel or Contant. It is other letter ");
    
    }       
}
