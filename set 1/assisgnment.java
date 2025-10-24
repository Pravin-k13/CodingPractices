import java.util.*;
public class assisgnment {
    public static void main(String[] args) {
        int ans=0;
        String str1="world wide web";
        char[] arr=str1.toCharArray();
        Scanner og=new Scanner(System.in);
        for (int i = 1; i <= 26; i++) {
            char letter = (char) ('a' + (i - 1));
            for(int j=0;j<26;j++)
            if(letter==arr[j])
            {
            System.out.print(" " + i);
            }
    }
}
}
