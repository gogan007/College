import java.util.Scanner;

public class P_22 {
     public static int findMin(int[] arr, int n) {
         if (n == 1) {
            return arr[0];
        }
         return Math.min(arr[n - 1], findMin(arr, n - 1));
    }

    public static void main(String[] args) {
         int[] numbers = {15, 60, -6, 0, 2};

         int smallest = findMin(numbers, numbers.length);

         Scanner scanner = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        int userInput = scanner.nextInt();

         int product = userInput * smallest;

         System.out.println("Smallest number in the array: " + smallest);
        System.out.println("Product of your input and the smallest number: " + product);
          scanner.close();
    }
}

