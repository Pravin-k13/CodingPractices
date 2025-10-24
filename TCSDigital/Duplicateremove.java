package TCSDigital;

import java.util.Arrays;

public class Duplicateremove {
    public static void main(String[] args) {
        int [] arr={4,5,0,1,9,5,0,4,2};
        int count=0,index=0;
        boolean []ar= new boolean[arr.length];
        for (int i = 0; i < ar.length; i++) {
            ar[i]=true;
        }
        for (int i = 0; i < arr.length; i++) {
            for (int j = i+1; j < arr.length; j++) {
                if(arr[i]==arr[j])
                {
                    ar[j]=false;
                    count++;
                }
            }
        }
        int []ans=new int[arr.length-count];
        for (int i = 0; i < ar.length; i++) {
            if(ar[i])
            {
                ans[index++]=arr[i];
            }
        }
        System.out.println(Arrays.toString(ans));
    }
}
