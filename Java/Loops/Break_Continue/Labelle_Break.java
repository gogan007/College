public class Labelle_Break {
    public static void main(String[] args) {
       external : for (int i=0;i<5;i++)
        {
           for (int j=0;j<5;j++)
            {
                if (i==2)
                break external;
                System.out.print(j+" ");
                
            }
                System.out.println();

        }
    }
    
}
