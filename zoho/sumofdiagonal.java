public class sumofdiagonal {
    public static void main(String[] args) {
        int[][] mat={
            {1,2,3},
            {4,5,6},
            {7,8,9}
        };
        int size=mat.length,sum1=0,temp1,sum2=0,temp2,first,last=mat.length-1;
        for(int i=0;i<size;i++)
        {
            temp1=mat[i][i];
            sum1+=temp1;
        }
        for(int j=0;j<size;j++)
        {
            first=j;
            if(first!=last)
            {
                temp2=mat[first][last];
                sum2=sum2+temp2;
            }
            last--;
        }
        System.out.println(sum2+sum1);
    }
}
