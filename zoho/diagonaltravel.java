public class diagonaltravel {
    public static void main(String[] args) {
        int[][] mat={
            {1,2,3},
            {4,5,6},
            {7,8,9}
        };
        int size=mat.length,sum1=0,temp1,sum2=0,temp2,first=0,last=0,index=0,n=0;boolean dir=true,half=true;
        int [] travel=new int[size*size];
        // for(int i=0;i<size;i++)
        // {
        //     temp1=mat[i][i];
        //     sum1+=temp1;
        // }
        for(int j=0;j<size*size;j++)
        {
            if(n==size)
            {
                half=false;
            }
            if(half)
            {
                if(dir) //
                {
                    travel[j]=mat[first][last];
                    first--;
                    last++;
                    if(first==0 || last==0)
                    {

                    }
                }
                else
                {
                    travel[j]=mat[first][last];
                    first++;
                    last--;
                }
            }
            else
            {
                if(dir)
                {
                    travel[j]=mat[first][last];
                    first++;
                    last--;
                }
                else
                {
                    travel[j]=mat[first][last];
                    first--;
                    last++;
                }
            }
        }
        System.out.println(sum2+sum1);
    }
}
