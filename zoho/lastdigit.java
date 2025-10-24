import java.util.Scanner;

public class lastdigit {
    public static void main(String[] args) {
        Scanner og =new Scanner(System.in);
        int n=og.nextInt();
        int lst=n/100;
        while(n>lst)
        {
            int temp=n%10;
            lst=lst*10+temp;
            n=n/10;
        }
        System.out.println(lst);
    }
}
