public class Pattentriangle {
    public static void main(String[] args) {
        
        int n=4;
        for(int i=1;i<=n;i++)
        {
            for(int j=n;j>i;j--)
            {
                System.out.print(" ");
            }
            for(int k=i;k>=1;k--)
            {
                if(k==i||i==n)
                    System.out.print("*");
                else System.out.print(" ");
            }
            for(int j=i+1;j<=i*2-1;j++)
            {
                if(j==i*2-1||i==n)
                    System.out.print("*");
                else System.out.print(" ");
            }
            System.out.println();
        }
    }
}
