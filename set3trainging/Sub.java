// package set3trainging;

public class Sub {
    public static void main(String arg[])
    {
        String str="pwwkew",str1="";
        int index=0,count=0,att=0,last=0,max=0;
        char[] arr=str.toCharArray();
        char [] arr1=new char[str.length()];
        boolean atte=false;
        StringBuffer val=new StringBuffer();
        for(int i=0;i<str.length();i++)
        {
            if(!str1.contains(String.valueOf(str.charAt(i))))  
            {
                str1=val.append(str.charAt(i)).toString();
                last=str1.length();
            }
            else
            {
                val.setLength(0);                   
                str1 = val.append(str.charAt(i)).toString();
            }
            if(max<last) max=last;
        }
        System.out.println(str1+" "+max);
    }
}
