import java.util.Scanner;
class Main{
  public static void main(String arg[])
  {
  Scanner og=new Scanner(System.in);
  int size,current,jump=0;
  size=og.nextInt();
  int [] arr=new int[size];
  for(int i=0;i<size;i++)
  {
    arr[i]=og.nextInt();
  }
  if (size<0||arr[0]==0)
  {
    jump=0;
  }
  for(int i=0;i<size;)
  {
    if(arr[i]!=0)
    {
      current=arr[i];
      
    if(current>size-1)
    {
        jump++;
        break;
    }
      if(arr[current]!=0)
      {
        jump++;
        i+=current;
      }
      else{
        i++;
      }
    }
    else{
        i--;
    }
  }
  System.out.println(jump);
}
}