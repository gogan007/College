 
import java.util.Random;

public class P_11
{
	public static void main(String[] args)
	{
		int[][] matrix = new int[6][6];
		Random rand = new Random();

		for (int i = 0; i < 6; i++)
		{
			for (int j = 0; j < 6; j++)
			{
				matrix[i][j] = rand.nextInt(2);
			}
		}
		
		System.out.println("Generated Matrix:");
		for (int i = 0; i < 6; i++)
		{
			for (int j = 0; j < 6; j++)
			{
				System.out.print(matrix[i][j] + " ");
			}
			System.out.println();
		}

		boolean rowCheck = true;
		for (int i = 0; i < 6; i++)
		{
			int count = 0;
			for (int j = 0; j < 6; j++)
			{
				if (matrix[i][j] == 1)
				{
					count++;
				}
			}
			if (count % 2 == 0)
			{
				rowCheck = false;
				break;
			}
		}

		boolean colCheck = true;
		for (int i = 0; i < 6; i++)
		{
			int count = 0;
			for (int j = 0; j < 6; j++)
			{
				if (matrix[j][i] == 1)
				{
					count++;
				}
			}
			if (count % 2 == 0)
			{
				colCheck = false;
				break;
			}
		}

		if (rowCheck && colCheck)
		{
			System.out.println("Every row and column has an odd number of 1's.");
		} else
		{
			System.out.println("Not every row and column has an odd number of 1's.");
		}
	}
}
