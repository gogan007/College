import java.util.*;

public class P_23 {
    public static <T extends Comparator <T>> T min(T[][]arr) 
    {
        
        return Math.min(arr[size-1],min(arr,size-1));
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array row : ");
        int s1 = sc.nextInt();
        System.out.print("Enter array column : ");
        int s2 = sc.nextInt();

        int arr[] [] = new int[s1] [s2];
         
        
        {
            for (int i=0;i<s1;i++)
            {
             for (int j=0;j<s2;j++)
             {
                System.out.println("Enter [" + i + "] [" + j + "] element : ");
                arr [i][j] = sc.nextInt();
             }
            }
         System.out.println("Smallest number is : " + min(arr));
        sc.close();
         }
    }
}

