import java.util.Scanner;

public class charandnum {
    /**
     * @param args
     */
    public static void main(String[] args) {
        char last='`',current;
        int count=0,index=0;
        Scanner og=new Scanner(System.in);
        System.out.println("Enter the String: ");
        char[] str=og.nextLine().toCharArray();
        char[] str1= new char[str.length];
        for(int i=0;i<str.length;i++)
        {
            current=str[i];
            if(last==current)
            {
            // str1[index]=str[i];
            for(int j=0;j<str.length;j++)
            {
                if(str1[j]==current) break;
                if(str[j]==current)
                {
                    count++;
                }
            }
        }
            else
            {
                // str1[index+1]=count;
                str1[index]=str[i];
                index++;
                last=current;
                System.out.println(count);
                count=0;
            }
        }
        System.out.println(str1);
    }
}
