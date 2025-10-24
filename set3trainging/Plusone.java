// package set3trainging;

public class Plusone {
    public static void main(String[] args) {
        int [] arr ={9,8,7,6,5,4,3,2,1,0};
        long r=0;
        for(int i=0;i<arr.length;i++)
        {
            r=r*10+arr[i];
        }
        r++;
        String str=String.valueOf(r);
        int [] arr1=new int[str.length()];
        for(int i=str.length()-1;i>=0;i--)
        {
            int c=(int)(r%10);
            System.out.println(c);
            arr1[i]=c;
            r/=10;
        }
        System.out.println(str.length()+" ");
        for(int i=0;i<arr1.length;i++) System.out.print(arr1[i]);
        int num=123,su=0;
        while(num>0)
        {
            int temp=num%10;
            su=su+temp;
            num/=10;
        }
        System.out.println(su);
    }
}