package TCSDigital;

public class Frequencycheck {
    public static void main(String[] args) {
        String s="Programming";
        s=s.toLowerCase();
        char arr[]=s.toCharArray();
        int [] freq = new int[26];
        for(int i=0;i<s.length();i++)
        {
            freq[arr[i]-97]++;
        }
        int a=0;
        for (char i : arr) {
            System.out.println(arr[a++]+"-"+freq[i-97]);
        }
    }
}
