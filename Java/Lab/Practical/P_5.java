import java.util.Scanner;

public class P_5 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int a,b,c;
        
        System.out.print("Enter 1st number : ");
        a = s.nextInt();

        System.out.print("Enter 2nd number : ");
        b = s.nextInt();

        System.out.print("Enter 3rd number : ");
        c = s.nextInt();

        int max,mid,min;
         
        if(a > b){
            if(a > c){
               max = a;
               if(b>c){
                mid=b;
                min=c;
               }else{
                mid=c;
                min=b;
               }
            }else{
                max =c;
                mid =a;
                min =b;
            }
        }else{
            if(b > c){
                max=b;
                if(a>c){
                   mid=a;
                   min=c;
                }else{
                   min=a;
                   mid=c;
                }
            }else{
                max=c;
                mid=b;
                min=a;
            }
        }

        System.out.println("No in decreasing order : " + max + ' ' + mid + ' ' + min);
        s.close();

    }
}
