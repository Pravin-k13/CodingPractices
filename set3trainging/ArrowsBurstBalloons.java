// package set3trainging;

import java.util.Arrays;

public class ArrowsBurstBalloons {
    public static void main(String[] args) {
        int [][] arr={{3,9},{7,12},{3,8},{6,8},{9,10},{2,9},{0,9},{3,9},{0,6},{2,8}};
        Arrays.sort(arr,(a,b)->Integer.compare(a[1], b[1]));
        int count=1,end=arr[0][1];
        for(int i=1;i<arr.length;i++)
        {
            if(arr[i][0]>end)
            {
                count++;
                end=arr[i][1];
            }
        }
        for(int i=0;i<arr.length;i++)
        {
            for(int j=0;j<arr[0].length;j++)
            {
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
        System.out.println(count);
        
    }
}
