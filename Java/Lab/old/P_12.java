import java.util.*;
public class P_12 {
    public static void main(String[] args) {
        Random ran = new Random();
        for (int i=0;i<=100;i++){
           int num = ran.nextInt(49)+1;
        System.out.print(num + "  " );
        }

    }
}
