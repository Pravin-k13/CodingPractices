package TCSDigital;


public class Alpabitc {
    public static void main(String[] args) {
        String str="pravin13";
        String col="";
        char [] arr=str.toCharArray();
        for (char c : arr) {
            if(c>='0' && c<='9')
            {
                col+=c;
            }
        }
        for (char c : arr) {
            if((c=='a'||c=='e'||c=='i'||c=='o'||c=='u'))
            {
                col+=c;
            }
        }
        for (char c : arr) {
            if((c>='a' && c<'z')&&(c!='a'&&c!='e'&&c!='i'&&c!='o'&&c!='u'))
            {
                col+=c;
            }
        }
        System.out.println(col);
    }
}
