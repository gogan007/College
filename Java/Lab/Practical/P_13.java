import java.util.Scanner;
public class P_13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

		System.out.print("Enter Expression Like this (3+4) (3 + 4) : ");
		String exp = sc.nextLine().replace(" ", "");

		String[] expParts = exp.split("");

		if (expParts.length != 3)
		{
			System.out.println("Invalid input format, Please enter in the format: number operator number (e.g., 3 + 4)");
			return;
		}

		try
		{
			double no1 = Double.parseDouble(expParts[0]);
			double no2 = Double.parseDouble(expParts[2]);
			String op = expParts[1];
			double ans = 0;

			switch (op)
			{
			case "+":
				ans = no1 + no2;
				break;

			case "-":
				ans = no1 - no2;
				break;

			case "*":
				ans = no1 * no2;
				break;

			case "/":
				if (no2 != 0)
				{
					ans = no1 / no2;
				} else
				{
					System.out.println("Error : Division by Zero is not allowed");
				}
				break;

			default:
				System.out.println("Invalid operator! Use +, -, *, or /.");
				break;
			}

			System.out.println("Ans : " + ans);
		} catch (NumberFormatException e)
		{
			e.printStackTrace();
		}
    }
}
