import java.io.*;
import java.util.*;

class oddoreven{
	static void decimalToBinary(int num)
	{
String a=Integer.toBinaryString(num);
//String str1 = Integer.toString(a); 
int len=a.length();
		System.out.println(a.substring(len-1));
	}
	public static void main(String[] args)
	{
		Scanner og=new Scanner(System.in);
int nun=og.nextInt();
		decimalToBinary(nun);
	}
}
