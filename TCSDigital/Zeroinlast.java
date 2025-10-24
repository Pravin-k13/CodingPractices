package TCSDigital;

import java.util.Arrays;

public class Zeroinlast {
    public static void main(String[] args) {
        int [] arr={4,5,0,1,9,0,5,0};
        int count=0;
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]==0)
            {
                count++;
                arr=arrchange(i,arr,count);
            }
        }
        System.out.println(Arrays.toString(arr));
    }
    public static int[] arrchange(int st,int [] arr,int zer)
    {
        for (int i = st; i < arr.length-1; i++) {
            arr[i]=arr[i+1];
            if (arr.length-zer-1<=i) {
                arr[i]=0;
            }
        }
        return arr;
    }
}
