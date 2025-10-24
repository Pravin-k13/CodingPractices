public class reverse {
    public static void main(String[] args) {
        String str="house no : 123@ cbe";
        char[] arr=str.toCharArray();
        char[] arrrev=new char[arr.length];
        int j=0;
        while(j<=arrrev.length/2)
        {
            char temp=arr[j];
            arrrev[j]=arr[arr.length-1-j];
            arrrev[arr.length-1-j]=temp;
            j++;
        }
        for(int i=0;i<arr.length;i++)
        {
            // System.out.print(arrrev[i]);
            // if((arr[i]>='a'||arr[i]<'z')&&(arr[i]>='A'||arr[i]<'Z'))
            if(Character.isLetterOrDigit(arr[i]))
            {   
                System.out.print(arrrev[i]);
            }
            else
            {
                System.out.print(arr[i]);
            }
        }
        // System.err.println();
        // for(int i=0;i<arr.length;i++)
        // {
        //     System.out.print(arr[i]);
        // }
    }
}
