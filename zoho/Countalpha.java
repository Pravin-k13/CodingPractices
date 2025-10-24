public class Countalpha {
    public static void main(String[] args) {
        String str="aaaabbaabc";
        char[] arr=str.toCharArray();
        char[] arr1=new char[str.length()];
        int index=0,count=0;
        for(int i=0;i<arr.length;i++)
        {
            for(int j=0;j<arr1.length;j++)
            {
                if(arr[i]==arr1[j]){
                    count++;
                }
                else{
                    arr1[index]=arr[i];
                    index++;
                }
            }
        }
    }
}
