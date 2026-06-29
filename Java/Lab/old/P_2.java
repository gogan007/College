class P_2 {

    public static void main(String[] args) {
        double a,b,c,d,e,f;
          a = 3.4;
          b = 50.2;
          c = 44.5;
          d = 2.1;
          e = 0.55;
          f = 5.9;
        
        if (a * e - b * d == 0) {
            System.out.println("No unique solution exists.");
            return; 
        }

        double x = (c * e - b * f) / (a * e - b * d);
        double y = (a * f - c * d) / (a * e - b * d);

        System.out.println("value of x = " + x);
        System.out.println("value of y = " + y);
    }
}