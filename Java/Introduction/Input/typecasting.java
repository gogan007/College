 class typecasting
{
public static void main(String[] args) {

    // automatic OR implicit 

    short sh = 123;
    int i = sh;
    System.out.println(sh);
    System.out.println(i);

    float fl = 123.4567f;
    double db = fl;
    System.out.println(fl);
    System.out.println(db);

    // explicit OR manually 

    int i1 = 12345678;
    short sh1 = (short)i1;
    System.out.println(i1);
    System.out.println(sh1);

    double db1 = 1236445.676450;
    float fl1 = (float) db1;
    System.out.println(db1);
    System.out.println(fl1);

}
}