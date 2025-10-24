import java.util.*;
class array1{
public static void main(String arg[]){
Scanner og=new Scanner(System.in);
int size=og.nextInt();
int [] arr=new int[size];

for(int i=0;i<size;i++)
{
arr[i]=og.nextInt();
}
for(int i=0;i<size;i++)
{
System.out.print(arr[i]+"\t");
}
}}