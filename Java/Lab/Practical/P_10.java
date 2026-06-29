import java.util.Scanner;

public class P_10 {
        static void reverse(int arr[]){
              int i=0;
              int j=arr.length-1;
              while(i<j){
                  int temp=arr[i];
               arr[i]=arr[j];
               arr[j]=temp;
                  j--;
                  i++;
              }
              print(arr);
        }
      static void print(int arr[]){
          for(int i:arr){
              System.out.print(i+" ");
          }
      }
      public static void main(String[] args) {
          Scanner s=new Scanner(System.in);
          int arr[]=new int [10];
          System.out.print("enter 10 number : ");
          for(int i=0;i<arr.length;i++){
              arr[i]=s.nextInt();
          }
          System.out.println("You Entered number is : ");
          print(arr);
          System.out.println("\nReverse number is : ");
          reverse(arr);
          s.close();

      }
}
