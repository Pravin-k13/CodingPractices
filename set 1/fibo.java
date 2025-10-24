public class fibo {
    public static void main(String[] args) {
        int st=-1,ans,se=1;
        for(int i=0;i<5;i++)
        {
            ans=st+se;
            st=se;
            se=ans;
            System.out.println(ans);
        }
    }
}
