import java.util.*;
class sum {
int newno,sum,ans1=0; 
int cal(int temp)
{

while(temp>0){
sum=temp%10;
ans1+=sum;
temp=temp/10;
}
int la=ans1;
ans1=0;
return la;
}
    public static void main(String args[]) 
    { 
int number,reverse=0;
sum obj=new sum();
Scanner og=new Scanner(System.in);
//int no=og.nextInt();
number=og.nextInt();
while(number != 0)   
{  
int remainder = number % 10;  
reverse = reverse * 10 + remainder;  
number = number/10;  
}
/*while(num!=0)
{
sum+=num%10;
num/=10;
if(sum>9&&num==0)
{
num=sum;
sum=0;
}
}*/
System.out.println(reverse);
//int abc=obj.cal(reverse);
//System.out.println(abc);
//System.out.println(obj.cal(abc));
    } 
}

