class output
{
    public static void main(String[] args) {
        System.out.println(Math.PI);
        System.out.print("\n"+Math.PI);
        System.out.printf("\n%.2f",Math.PI);
        int x = 1234;
        System.out.printf("\n%7d",x);
        System.out.format("\n%d",++x);
        float fl = 123.456f;
        System.out.printf("\n%.5f",fl);
        System.out.printf("\n%17.5f",fl);

        System.err.println("\nI am an error");
        System.err.print("I am an error");
        System.err.printf("\nI am an error");
        System.err.format("\nI am an error");

    }
}