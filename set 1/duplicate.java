import java.util.*;
public class duplicate {
    public static void main(String arg[])
    {
        int m1,len,i=0,count=0;
        Scanner og=new Scanner(System.in);
        int size=og.nextInt();
        int [] arr=new int[10];
        while(size>0){
            m1 = size % 10;
            arr[m1]=1;
            size /= 10;
        }
        for(int j=0;j<10;j++)
        {
            System.out.print(arr[j]);
        }
        for(int j=0;j<arr.length;j++)
        {
            System.out.print(arr[j]);
        }
        System.out.println();
        for(int j=0;j<5;j++)
        {
            for(int k=0;k<5;k++)
            {
                if(arr[j]==arr[k])
                {
                    count+=1;
                }
            }
        }
        System.out.println(count);
    }

}
