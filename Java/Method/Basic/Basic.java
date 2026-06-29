public class Basic {
    // without return typr and without parameter
    public static void myMethod()
    {
        System.out.println("I am a method.");
    }

    // without return typr and with parameter

    public static void myMethod(int i)
    {
        System.out.println("I am give you " + i + " throw Gpay.");
    }

    // with return typr and without parameter
    public static int myMethod1()
    {
        System.out.println("I am coming.............");
        return 7;
    }

    // with return typr and with parameter
    public static int myMethod1(int x,int y)
    { 
         return x + y;
    }

    public static void main(String[] args) {
        myMethod();
        myMethod(700);
        int value = myMethod1();
        System.out.println(value);
        value = myMethod1(7, 18);
        System.out.println(value);
         
    }
}
