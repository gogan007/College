import java.util.*;
class P_5 {
public static void main(String[] args) {
    int a,b,c,n1,n2,n3;
    System.out.println("Enter three numbers : ");
    Scanner s = new Scanner (System.in);
    a = s.nextInt();
    b = s.nextInt();
    c = s.nextInt();

    if(a > b){
        if(a > c){
           n1 = a;
           if(b>c){
            n2=b;
            n3=c;
           }else{
            n2=c;
            n3=b;
           }
        }else{
            n1 =c;
            n2 =a;
            n3 =b;
        }
    }else{
        if(b > c){
             n1=b;
             if(a>c){
                n2=a;
                n3=c;
             }else{
                n3=a;
                n2=c;
             }
        }else{
            n1=c;
            n2=b;
            n3=a;
        }
    }
    System.out.println("thr number in decreasing order : " + n1 + " " + n2 + " " + n3);
 
    s.close();
    }    
}
