import java.util.Scanner;

public class captial {
    public static void main(String[] args) {
        int nu,squr,num,ans=0;
        Scanner og=new Scanner(System.in);
        nu=og.nextInt();
        squr=nu*nu;
        while (squr>0) {
            num=squr%10;
            System.out.print(num+" ");
            squr=squr/10;
            ans=num+ans;
        }
        System.out.println(" = "+ans);
    }
}
