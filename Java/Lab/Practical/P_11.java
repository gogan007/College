import java.util.Random;

public class P_11 {
    public static void main(String[] args)
	{
		int[][] arr = new int[6][6];
		Random r = new Random();

		for (int i=0;i<6;i++)
		{
			for (int j=0;j<6;j++)
			{
				arr[i][j] = r.nextInt(2);
			}
		}

		System.out.println("Generated Matrix:");
		for (int i=0;i<6;i++)
		{
			for (int j=0;j<6;j++)
			{
				System.out.print(arr[i][j] + " ");
			}
			System.out.println();
		}

		boolean row_Check = true;
		for (int i=0;i<6;i++)
		{
			int count = 0;
			for (int j=0;j<6;j++)
			{
				if (arr[i][j] == 1)
				{
					count++;
				}
			}
			if (count % 2 == 0)
			{
				row_Check = false;
				break;
			}
		}

		boolean col_Check = true;
		for (int i=0;i<6;i++)
		{
			int count = 0;
			for (int j=0;j<6;j++)
			{
				if (arr[j][i] == 1)
				{
					count++;
				}
			}
			if (count % 2 == 0)
			{
				col_Check = false;
				break;
			}
		}

		if (row_Check==true && col_Check==true)
		{
			System.out.println("Every row and column has an odd number of 1's.");
		} else
		{
			System.out.println("Every row and column has not an odd number of 1's.");
		}
	}
}
