package TCSDigital;

public class BinarytoDecimal {
    public static void main(String[] args) {
        int bi=111;
        int base=1;
        int dec=0;
        while(bi>0)
        {
            int temp=bi%10;
            bi/=10;
            temp*=base;
            dec+=temp;
            base*=2;
        }
        System.out.println(dec);
    }
}
