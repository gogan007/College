public class GretestNumber {

    static void greatest(int a,int b)
    {
        if (a>b)
            System.out.println(a + " is a greatest number.");
        else
            System.out.println(b + " is a greatest number.");
        
    }

    static void greatest(int a,int b,int c)
    {
        if (a>b && a>c)
            System.out.println(a + " is a greatest number.");

        else if (b>a && b>c)
            System.out.println(b + " is a greatest number.");
        else
        System.out.println(c + " is a greatest number.");
    }
    public static void main(String[] args) {
        greatest(3,7);
        greatest(7,18);
        greatest(7,3);
        greatest(7,18,45);
        greatest(18,7,45);
        greatest(7,45,18);
        greatest(45,18,7);

    }
}
