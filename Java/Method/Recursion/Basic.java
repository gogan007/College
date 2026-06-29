 public class Basic {
    static void print(int num)
    {
        System.out.println(num); // work
        if (num>0)
        print(num-1); // call

    }
    public static void main(String[] args) {
        print(7);
        
    }
    
}
