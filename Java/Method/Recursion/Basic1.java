public class Basic1 {
    static void print(int num)
    {
       
        if (num>0)
        print(num-1); // call
        System.out.println(num); // work
    }
    public static void main(String[] args) {
        print(7);
        
    }
    
}
