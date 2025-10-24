package TCSDigital;

public class Anagaram {
    public static void main(String[] args) {
        String s1="abc";
        String s2="home";
        int[] s1ar=new int[26];
        int[] s2ar=new int[26];
        boolean fl=false;
        for (int i = 0; i < s1.length(); i++) {
            s1ar[s1.charAt(i)-97]++;
        }
        for (int i = 0; i < s1.length(); i++) {
            s2ar[s2.charAt(i)-97]++;
        }
        for (int i = 0; i < s2ar.length; i++) {
            if(s1ar[i]!=s2ar[i])
            {
                fl=true;
                break;
            }
        }
        if(!fl)
        {
            System.out.println("Anagram");
        }
        else
        {
            System.out.println("Not anagram");
        }
    }
}
