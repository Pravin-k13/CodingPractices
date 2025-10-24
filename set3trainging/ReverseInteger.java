// package set3trainging;

public class ReverseInteger {
    public static void main(String[] args) {
        long num=1534236469;
        int rev=0,check=2147483647;
        while(num!=0)
        {
            int temp=(int)(num%10);
            rev=rev*10+temp;
            num/=10;
        }
        if(rev>Integer.MAX_VALUE||rev<Integer.MIN_VALUE) System.out.println("0");
        System.out.println(rev);
    }
}
