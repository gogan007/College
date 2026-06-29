import java.util.Random;

public class P_12 {
    public static void main(String[] args) {
         // seeds 1000
        Random r = new Random(1000);

		for (int i=1;i<=100;i++)
		{
			int r_No = r.nextInt(49) + 1;
            if (r_No/10==0)
            System.out.print(" ");
			System.out.print(r_No + " ");

			if (i % 10 == 0)
			{
				System.out.println();
			}
		}
    }
}
