import java.util.Scanner;

public class nthpalin {
    static int count=0;
    boolean check(int num)
    {
        int te,ans=0,ch=num;
        while(ch>0)
        {
        te=ch%10;
        ans=ans*10+te;
        ch/=10;
        }
        if(ans==num)
        {
            count++;
        return true;
        }
        return false;
    }
    public static void main(String arg[])
    {
        int i;
        Scanner og = new Scanner(System.in);
        int nu = og.nextInt();
        nthpalin obj=new nthpalin();
        int pri=2;
        boolean prime,pal=true;
        System.out.println("First "+nu+" palindromic prime numbers:");
        while(count<nu) {

                        if ((pri  % 2 == 0 || pri  % 3 == 0 || pri  % 5 == 0 || pri % 7 == 0||pri%11==0)&&(pri !=2 && pri !=3 && pri !=5 && pri!=7&&pri!=11)) 
                        {
                            prime=false;
                        } 
                        else 
                        {
                            prime=true;
                            pal=obj.check(pri);
                        }
                        if(prime&&pal)
                        {
                            System.out.println(pri);
                        }
                        pri++;
                }
    }
}