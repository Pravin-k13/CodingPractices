public class ToeplitzMatrix {
    public static void main(String[] args) {
        int[][] mat={
            {1,2,3},
            {4,1,6},
            {7,8,1}
        };
        for(int i=0;i<mat.length;i++)
        {
            for(int j=0;j<mat[0].length;j++)
            {
                if(j==mat[0].length-1 || i!=mat.length)
                {
                    j++;
                }
            }
        }
    }
}
