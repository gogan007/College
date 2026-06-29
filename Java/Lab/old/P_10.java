 
import java.util.Scanner;

public class P_10
{
	public static void reverseArray(int a[])
	{

		System.out.println("\nDesc : ");
		for (int i = a.length - 1; i >= 0; i--)
		{
			System.out.print(a[i] + "\t");
		}

	}

	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);

		int[] a = new int[10];

		for (int i = 0; i < a.length; i++)
		{
			System.out.println("Enter the value of a[" + i + "] : ");
			a[i] = sc.nextInt();
		}

		System.out.println("Asc : ");
		for (int i : a)
		{
			System.out.print(i + "\t");
		}

		reverseArray(a);
		
		sc.close();
	}
}
