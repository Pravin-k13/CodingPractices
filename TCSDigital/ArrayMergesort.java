package TCSDigital;

import java.util.Arrays;

public class ArrayMergesort {
    public static int[] newsort(int[] arr)
    {
        for(int i=0;i<arr.length-1;i++)
        {
            for (int j = 0; j < arr.length-1-i; j++) {
                if(arr[j]>arr[j+1])
                {
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
            }
        }
        return arr;
    }
    public static void main(String[] args) {
        int []arr1={1,5,3,0,9};
        int []arr2={2,6,4,8};
        int [] result=new int[arr1.length+arr2.length];
        arr1=newsort(arr1);
        arr2=newsort(arr2);
        int i = 0, j = 0, k = 0;

        while (i < arr1.length && j < arr2.length) {
            if (arr1[i] <= arr2[j]) {
                result[k++] = arr1[i++];
            } else {
                result[k++] = arr2[j++];
            }
        }
        // Copy remaining elements (if any)
        while (i < arr1.length) result[k++] = arr1[i++];
        while (j < arr2.length) result[k++] = arr2[j++];
        System.err.println(Arrays.toString(result));

    }
    
}
