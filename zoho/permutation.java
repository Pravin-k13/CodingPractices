public class permutation {
    public static void main(String[] args) {
        String input="abc";
        for(int i=0;i<=input.length();i++)
        {
            perm("",input,i);

        }
    }
    public static void perm(String prefix,String remaining, int length)
    {
        if(prefix.length()==length)
        {
            System.out.println(prefix);
            return;
        }
        for(int i=0;i<remaining.length();i++)
        {
            char ch=remaining.charAt(i);
            String newRemaining = remaining.substring(0,i) + remaining.substring(i+1);
            perm(prefix+ch, newRemaining, length);
        }
    }
}
