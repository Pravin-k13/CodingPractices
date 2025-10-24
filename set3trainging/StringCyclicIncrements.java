// package set3trainging;

public class StringCyclicIncrements {
    public static void main(String[] args) {
        String str1="zc",str2="ad";
        for(int i=0;i<str1.length();i++)
        {
            for(int j=0;j<str2.length();j++)
            {
                if((str1.charAt(i)==str2.charAt(j)-1)||str1.charAt(i)-25==str2.charAt(j))
                {
                    System.out.println(str1.charAt(i)+" "+(char)(str2.charAt(j)-1));
                }
            }
        }
    }
}
