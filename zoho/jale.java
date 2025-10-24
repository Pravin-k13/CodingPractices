public class jale {

    public static void main(String[] args) {
        int [][] mat={
            {1,2,3},
            {4,5,6},
            {7,8,9}
        };
        byte len=(byte)mat.length;
        for(int i=0;i<mat.length;i++)
        {  
            int rl=len-1,j=0;
            while(j<rl)
            {
                int temp=mat[i][rl];
                mat[i][rl]=mat[i][j];
                mat[i][j]=temp;
                j++;
                rl--;
            }
        }
        for(int l=0;l<3;l++)
        {
            for(int k=0;k<3;k++)
            {
                
                System.out.println(mat[l][k]);
            }
        }
    }
}