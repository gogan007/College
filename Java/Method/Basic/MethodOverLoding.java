public class MethodOverLoding {
    static int sum (int a, int b)
    {
        return a+b;
    }

    static int sum (int a, int b,int c)
    {
        return a+b+c;
    }

    static double sum (double a, double b)
    {
        return a+b;
    }

    static double sum (double a, double b,double c)
    {
        return a+b+c;
    }
    public static void main(String[] args) {
         System.out.println("Sum = " + sum(7,18));
         System.out.println("Sum = " + sum(7,18.7));
         System.out.println("Sum = " + sum(7.18,18));
         System.out.println("Sum = " + sum(7.18,18.7));
         System.out.println("Sum = " + sum(7,18,45));
         System.out.println("Sum = " + sum(7.7,18,45));
         System.out.println("Sum = " + sum(7,18.7,45));
         System.out.println("Sum = " + sum(7,18,45.7));
         System.out.println("Sum = " + sum(7.7,18.7,45));
         System.out.println("Sum = " + sum(7.7,18,45.7));
         System.out.println("Sum = " + sum(7,18.7,45.7));
         System.out.println("Sum = " + sum(7.7,18.7,45.7));





        
    }
}
