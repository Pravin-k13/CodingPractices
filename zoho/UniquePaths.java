public class UniquePaths {
   public static void main(String[] args) {
    int m=3,n=7;
    int[][] mat=new int[m][n];
    for(int i=0;i<n;i++)
    {
        mat[0][i]=1;
    }
    for(int i=0;i<m;i++)
    {
        mat[i][0]=1;
    }
    for(int i=1;i<m;i++)
    {
        for(int j=1;j<n;j++)
        {
            mat[i][j]=mat[i][j-1]+mat[i-1][j];
        }
    }
    System.out.println(mat[m-1][n-1]);
   } 
}
