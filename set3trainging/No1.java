// package set3trainging;

import java.util.Scanner;

public class No1 {
    public static void main(String[] args) {
        int a=5,b=1;
        Scanner og =new Scanner(System.in);
        int n=og.nextInt();
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<i;j++)
            {
                System.out.print("* ");
            }
            System.out.println();
        }
        for(int i=n;i>0;i--)
        {
            for(int j=i;j>0;j--)
            {
                System.out.print("* ");
            }
            System.out.println();
        }
        // System.out.println(5^9);
    }
    
}
