import java.util.Scanner;
class karika{
  public static void main(String arg[])
  {
    Scanner og=new Scanner(System.in);
    int num=og.nextInt();
    int power=num*num;
    int rev=0,c=0,i=0,st=0,ed=0,an=num;
    System.out.println(an);
    while(power>0)
    {
      int temp=power%10;
      rev=rev*10+temp;
      power/=10;
      c++;
    }
    System.out.println(c);
    int []arr=new int[c+1];
    while(rev>0)
    {
      int temp=rev%10;
      arr[i]=temp;
      i++;
      rev/=10;
    }
    // if(arr.length/2==0)
    // {
      int start=0,end=arr.length/2;
      for(int z=0;z<arr.length/2;z++)
      {
        st=st*10+arr[start];
        start++;
      }
      System.out.println(st);
      for(int z=arr.length/2;z<arr.length-1;z++)
      {
        ed=ed*10+arr[end];
        end++;
      }
      System.out.println(ed);
    // }
    // else{
    //     int start=0,end=arr.length/2;
    //   }
      if(st+ed==an)
      {
        System.out.println((st+ed)+" Kaprekar Number");
      }
      else{
        System.out.println((st+ed)+" Not a Kaprekar Number");
      }
    }
  }