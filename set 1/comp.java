import java.util.*;
public class comp {
int la,ans,m1,m2,m3;
int fact(int no1,int no2,int no3)
{
while(no1>0||no2>0||no3>0)
{
m1=no1%10;
no1/=10;
m2=no2%10;
no2/=10;
m3=no3%10;
no3/=10;
gret(m1,m2,m3);
}
return 0;
}
void gret(int m1,int m2,int m3)
{
if(m1>m2)
{
if(m1>m3){
System.out.print(m1);
}
else {
if(m3>m2)
{
System.out.print(m3);
}
}
}
else
{
System.out.print(m2);
}

}
    public static void main(String[] args) {
int m,n,sum=0,temp;        
Scanner og=new Scanner(System.in);
int no1=og.nextInt();
int no2=og.nextInt();
int no3=og.nextInt();
comp obj=new comp();
obj.fact(no1,no2,no3);
}
}