// package wipro.FlowControlStatements;

import java.util.Scanner;

public class exp1b {
    static void     lastdigit(int n,int m)
    {
        if(m%10==n)
        {
            System.out.println("true");
        }
        else
        {
            System.out.println("false");
        }
    }
    public static void main(String[] args) {
        Scanner og=new Scanner(System.in);
        int n=og.nextInt(),m=og.nextInt();
        lastdigit(n,m);
    }
}
