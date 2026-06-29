class Logical_vs_Bitwice {
    public static void main(String[] args) {
        int num1 = 7;
        int num2 = 8;
        int num3 = 9;

        // Logical   &&   ||    !      do not check 2nd condition
        // Bitwice   &    |     !      check both condition
        System.out.println(num1>num2 && num2++>num3);
        System.out.println(num2);
        System.out.println(num1>num2 & num2++>num3);
        System.out.println(num2);

        System.out.println(num1>num2 || num2++>num3);
        System.out.println(num2);
        System.out.println(num1>num2 | num2++>num3);
        System.out.println(num2);


    }
}
