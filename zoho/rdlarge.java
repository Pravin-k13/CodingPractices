import java.util.Scanner;

public class rdlarge {
    public static void main(String[] args) {
        Scanner og=new Scanner(System.in);
        int n=og.nextInt();
        int [] arr=new int[n];
        for(int i=0;i<n;i++)
        {
            arr[i]=og.nextInt();
        }
        int max2=0,max3=0,max1=0;
        for(int i=0;i<arr.length;i++)
        {
            if(max1<arr[i])
            {
                max3=max2;
                max2=max1;
                max1=arr[i];
            }
        
        }
        System.out.println(max3);
    }
}
