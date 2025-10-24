// package set3trainging;

public class SpiralMatrixII {
    public static void main(String[] args) {
        int n=4,top=0,down=n-1,left=0,right=n-1,count=1;
        int [][] arr=new int[n][n];
        while(left<=right && top<=down)
        {
            for(int i=left;i<=right;i++)
            {
                arr[top][i]=count++;
            }
            top++;
            for(int i=top;i<=down;i++)
            {
                arr[i][right]=count++;
            }
            right--;
            for(int i=right;i>=left;i--)
            {
                arr[down][i]=count++;
            }
            down--;
            for(int i=down;i>=top;i--)
            {
                arr[i][left]=count++;
            }
            left++;
        }
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<n;j++)
            {
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
    }
}
