// package set3trainging;

public class FirstUnique {
    public static void main(String[] args) {
        String str="aaaaaaaaaaaaaaaaaaaaaaa";
        char[] arr=new char[26];
        char prev=str.charAt(0);
        for(char c:str.toCharArray())
        {
            arr[c-'a']++;
        }
        for(int i=0;i<str.length();i++)
        {
            if(arr[str.charAt(i)-'a']==1) 
            {
                System.out.println(str.charAt(i));
                break;
            }
        }
        System.out.println("-1");
    }
}

