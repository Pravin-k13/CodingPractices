// package set3trainging;

public class ReverseEveryString {
    public static void main(String[] args) {
        String s="Let's take LeetCode contes";
        String[]arr= s.split(" ");
        for (int j = 0; j < arr.length; j++) {
            for(int k=arr[j].length()-1;k>=0;k--)
            {
                System.out.print(arr[j].charAt(k));
            }
            System.out.print(" ");
        }
    }
}
