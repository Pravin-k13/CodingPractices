// package set3trainging;
import java.util.*;

public class TransformArraybyParity {
    public static void main(String[] args) {
        int [] arr = {1,2,3,8,6,9,11};
        int n = arr.length;
        int[] a = new int[n];
        for(int i=0;i<n;i++)
        {
            if(arr[i]%2==0)
            {
                a[i]=0;
            }
            else{
                a[i]=1;
            }
        }
        Arrays.sort(a);
        System.out.print(Arrays.toString(a));
    }
}
