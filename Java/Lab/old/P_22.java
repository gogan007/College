import java.util.*;

public class P_22 {
    public static int min(int arr[],int size)
    {
        if (size==1)
        {
            return arr[0];
        }
        return Math.min(arr[size-1],min(arr,size-1));
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size : ");
        int size = sc.nextInt(); 

        int arr[] = new int[size];
         
        
        {
            for (int i=0;i<arr.length;i++)
            {
                System.out.print("Enter " + i + "th elemrnt : ");
                arr[i] = sc.nextInt();
            }
        }
        System.out.println("Smallest number is : " + min(arr, arr.length));
        sc.close();
        
    }
}
