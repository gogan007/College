class Swap
{
    public static void main(String[] args) {
        int num1 = 7;
        int num2 = 18;
        System.out.println("Before swapping : num1 = "+ num1 + " and num2 = "+ num2);
        int temp = num1;
        num1 = num2;
        num2 = temp;
        System.out.println("1st swapping : num1 = "+ num1 + " and num2 = "+ num2);

        num1 = num1 + num2;
        num2 = num1 - num2;
        num1 = num1 - num2;
        System.out.println("2nd swapping : num1 = "+ num1 + " and num2 = "+ num2);

        num1 = num1 * num2;
        num2 = num1 / num2;
        num1 = num1 / num2;
        System.out.println("3rd swapping : num1 = "+ num1 + " and num2 = "+ num2);

    }
}