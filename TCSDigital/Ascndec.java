package TCSDigital;

import java.util.Arrays;

public class Ascndec {
    public static void main(String[] args) {
        // int [] arr={1,2,3,4,5,6,7,8,9};
        int [] arr={1,2,3,1,2,3};
        arr=asc(arr,arr.length/2);
        arr=dec(arr,arr.length/2);
        System.out.println(Arrays.toString(arr));
    }
    public static int [] asc(int[] arr,int end)
    {
        for (int i = 0; i < end; i++) {
            for (int j = i+1; j < end; j++) {
                if(arr[i]>arr[j])
                {
                    int temp=arr[i];
                    arr[i]=arr[j];
                    arr[j]=temp;
                }
            }
        }
        return arr;
    }
    public static int [] dec(int[] arr,int st)
    {
        for (int i = st; i < arr.length; i++) {
            for (int j = i+1; j < arr.length; j++) {
                if(arr[i]<arr[j])
                {
                    int temp=arr[i];
                    arr[i]=arr[j];
                    arr[j]=temp;
                }
            }
        }
        return arr;
    }
}
