// package set3trainging;

import java.util.ArrayList;
import java.util.List;

public class Generatebinarylist {
    public static void main(String[] args) {
        int n=18,count=0;;
            List li =new ArrayList<>();
            int up=(int) Math.pow(2, n);
            Generatebinarylist obj=new Generatebinarylist();
            for(int i=0;i<up;i++)
            {
                String arr;
                String pass=Integer.toBinaryString(i);
                // System.out.println(Integer.toBinaryString(i));
                if(pass.length()!=n)
                {
                    // System.out.println(pass.length()+ " "+i);
                    pass=obj.addzero(pass,n);
                }
                arr=obj.check(pass);
                if(arr!=null)  System.out.println(arr+ "  "+count++);
            }
        }
        String addzero(String num,int n)
        {
            String abc=new String();
            StringBuffer ab= new StringBuffer(num);
            for(int i=0;i<n-num.length();i++)
            {
                abc=ab.insert(0, "0").toString();
            }
            return abc;
        }
        String check(String num)
        {
            char [] arr=num.toCharArray();
            // char [] arr={'0','0','0'};
            char pre=num.charAt(0);
            for(int i=1;i<arr.length;i++)
            {
                if(pre=='0' && arr[i]=='0')
                {
                    // System.out.println("false");
                    return null;
                }
                // else System.out.println("true");
                pre=arr[i];
            }
            pre=' ';
            return num;
        }
}
