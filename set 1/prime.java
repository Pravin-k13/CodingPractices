import java.util.*;
class prime{
public static void main(String arg[])
{
Scanner og=new Scanner(System.in);
int nu=og.nextInt();
if(nu!=1||nu!=2||nu!=3||nu!=5)
{
if(nu%2==0||nu%3==0||nu%5==0)
{
System.out.println("Not prime");
}
else{
System.out.println("prime");
}
}
else{
System.out.println("prime");
}
}
}