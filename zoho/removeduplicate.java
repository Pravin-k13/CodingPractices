public class removeduplicate {
    public static void main(String[] args) {


        // this is for character
        String s="{[()]}^^^]]]]]]]]{{{{}";
        int index=0;
        char [] str= s.toCharArray();
        char [] str1=new char[str.length];
        for(int i=0;i<str.length;i++)
        {
            boolean dup=false;
            for(int j=0;j<index;j++)
            {
                if(str[i]==str1[j])
                {
                    dup=true;
                    break;
                }
            }
            if(!dup)
            {
                str1[index]=str[i];
                index++;
            }
        }
        for(int i=0;i<index;i++)
        {
            System.out.print(str1[i]);
        }



        // this is for integer


        // int[] arr={1,2,2,1,3,0,3,2,4};
        // int[] arr1=new int[arr.length];
        // int a,index=0;
        // for(int i=0;i<arr.length;i++)
        // {
        //     boolean dup=false;
        //     a=arr[i];
        //     for(int j=0;j<index;j++)
        //     {

        //         if(a==arr1[j])
        //         {
        //             dup=true;
        //             break;
        //         }
        //     }
        //     if(!dup)
        //     {
        //         arr1[index]=a;
        //         index++;
        //     }
        // }
        // for(int i=0;i<index;i++)
        // {
        //     System.out.print(arr1[i]+" ");

        // }
    }
}
