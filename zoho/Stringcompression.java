public class Stringcompression {
    public static void main(String[] args) {
        String str="aaabbbccccaa";
        char previous;
        char[] arr=str.toCharArray();
        previous=arr[0];
        int count=1;
        for(int i=1;i<arr.length;i++)
        {
            if(previous==arr[i])
            {
                count++;
            }
            else
            {
                System.out.print(previous+""+count);
                count=1;
                previous=arr[i];
            }
        }
        System.out.print(previous+""+count);
    }
}
