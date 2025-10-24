public class ReshapetheMatrix {
    public static void main(String[] args) {
        int[][] mat={
            {1,2,3},
            {4,5,6},
            {7,8,9}
        };
        int r=3,c=3,index=0;
        int [][] mat2=new int[r][c];
        boolean posi=false;
        int [] arr=new int[mat.length*mat.length];
        if((r*c)==(mat.length*mat[0].length))
        {
            posi=true;
        }
        if(posi)
        {
            for(int i=0;i<mat.length;i++)
            {
                for(int j=0;j<mat.length;j++)
                {
                    arr[index]=mat[i][j];
                    index++;
                }       
            }
            index=0;
            for(int i=0;i<r;i++)
            {
                for(int j=0;j<c;j++)
                {
                    mat2[i][j]=arr[index];
                    index++;
                }       
            }       
        }
        for(int i=0;i<r;i++)
            {
                for(int j=0;j<c;j++)
                {
                    System.out.print(mat2[i][j]+" ");
                }       
                System.out.println();
            }     
    }
}
