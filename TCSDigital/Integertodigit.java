package TCSDigital;

public class Integertodigit {
    public static void main(String[] args) {
        int num=126578512;
        System.out.println(optimize(num));
    }
    public static int optimize(int num)
    {
        int sum=0;
        while(num>0)
        {
            int temp=num%10;
            sum+=temp;
            num/=10;
        }
        System.out.println(sum); 
        if(String.valueOf(sum).length()>1)
        {
            sum=optimize(sum);
        }
        return sum;
    }
}
