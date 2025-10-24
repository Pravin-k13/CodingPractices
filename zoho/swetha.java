public class swetha {
    public static void main(String[] args) {
        String str="df ghhg ghcxc gfbjv cdcfgbhj";
        char[] arr=str.toCharArray();
        String [] str1=new String[1];
        int index=0;
        StringBuilder temp= new StringBuilder();
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]!=' ')
            {
                temp.append(arr[i]);
            }
            else if(arr[i]==' ')
            {
                // str1[index]=temp;
                // index++;
                // temp=/0;
            }
        }
    }
}
