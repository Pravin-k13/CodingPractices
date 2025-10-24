// package set3trainging;

public class Sum3 {
    public static void main(String[] args) {
        int [] arr={-1,0,1,2,-1,-4};
        int hold,next1,next2,inc1=1,inc2=2;
        for(int i=0;i<arr.length;i++)
        {
            hold=i;
            next1=inc1;
            next2=inc2;
            if(inc2==hold || inc1==inc2)
            {
                inc2++;
                if(inc2==arr.length) inc2=0;
            }
            if(inc1==hold || inc1==inc2)
            {
                inc1++;
                if(inc1==arr.length) inc1=0;
            }
            System.out.println( hold+" "+inc1+" "+inc2);
        }
    }
}
