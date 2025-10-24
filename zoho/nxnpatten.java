public class nxnpatten {
    public static void main(String[] args) {
        String str="a1b15";
        str=str.toLowerCase();
        char[] arr=str.toCharArray();
        int num=0;
        char temp='0';
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]>='a' && arr[i]<='z')
            {
                
                temp=arr[i];
            }
            else
            {
                int j=i;
                if(arr[i+1]>='a' && arr[i+1]<='z')
                {
                    // while(!(arr[j]>='a' && arr[j]<='z'))
                    // {
                        num= arr[i]-48;
                        num*=10;
                        j++;
                    // }
                }
                else{
                    num= arr[i]-48;
                    }
                display(temp,num);
                num=0;
            }
        }   
    }
    public static void display(char a,int b)
    {   
        for(int i=0;i<b;i++)
        {
            System.out.print(a);
        }
    }
}
