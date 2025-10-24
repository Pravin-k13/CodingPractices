public class pattenhallow {
    public static void main(String[] args) {
        int n=10;
        char mat[][]=new char[n][n];
        for(int i=0;i<n;i++)
        {
            mat[0][i]='*';
        }
        for(int i=0;i<n;i++)
        {
            mat[i][0]='*';
        }
        for(int i=0;i<n;i++)
        {
            mat[n-1][i]='*';
        }
        for(int i=0;i<n;i++)
        {
            mat[i][n-1]='*';
        }
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<n;j++)
            {
                if(mat[i][j]=='*')
                {
                    System.out.print("*");
                }
                else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}
