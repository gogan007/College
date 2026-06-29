public class Labelle_Continue {
    public static void main(String[] args) {
       external : for (int i=0;i<5;i++)
        {
           for (int j=0;j<5;j++)
            {
                if (j==2)
                continue external;
                System.out.print(j+" ");
                
            }
                System.out.println("row" + i);

        }
    }
    
}
