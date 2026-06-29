 
import java.util.Scanner;

public class P_8
{
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter your number:");
		int n = sc.nextInt();

		while (n % 2 == 0)
		{
			System.out.print(" " + 2);
			n /= 2;
		}

		for (int i = 3; i <= n; i++)
		{

			if (n % i == 0)
			{
				System.out.print(" " + i);
				n /= i;
			}
		}
		sc.close();
	}
}
