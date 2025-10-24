package TCSDigital;

public class PartitonPalindrome
{
    // public static String palindrome(String s)
    // {
    //     for(int i=0,j=s.length()-1;i<j;i++,j--)
    //     {
    //         if(s.charAt(i)!=(s.charAt(j))) return "false"; 
    //     }
    //     return "true";
    // }
    public static void main(String[] args) {
        String s="aabaa";
        char [] arr=s.toCharArray();
        for( int i=0;i<arr.length-1;i++)
        {
            if(arr[i]==arr[i+1])  
            {
                // arr1[]
            }
            i++;
        }
        System.out.println();
    }
}