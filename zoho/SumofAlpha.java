public class SumofAlpha {
    public static void main(String[] args) {
        String str="Hello World";
        int total=0;
        str=str.toLowerCase();
        char[]arr=str.toCharArray();
        for(int i=0;i<str.length();i++)
        {
            int num=(int) arr[i];
            System.out.println(num);
            num-=96;
            if(arr[i]!='a'&& arr[i]!='e'&& arr[i]!='i' && arr[i]!='o'&& arr[i]!='u')
            {
                total+=num;
            }
        }
        System.out.println(total);
    }
}
