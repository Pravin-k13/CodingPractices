import java.util.*;
public class braket {
public static void main(String[] args) {
    Scanner og=new Scanner(System.in);
    // char[] str1=og.nextLine().toCharArray();
    String s="{[()]}";
    int n=1; boolean result=true;
    char[] str=s.toCharArray();
    for (char c : str) {
        if(c==str[str.length-n])
        {
            result=true;
            n++;
        }
        else{
            result=false;
            break;
        }
        
    }
    System.out.println(result);
}
	
}