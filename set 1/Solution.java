import java.util.*;

class Solution {
    public static void main(String arg[]) {
        int i=6, count = 3;
        Scanner og = new Scanner(System.in);
        int nu = og.nextInt();
	if (nu == 1) {
                i = 2;
		count = 1;
           }
            else if (nu == 2) {
                count = 2;
                i = 3;
            }
            else if (nu == 3) {
                count = 3;
                i = 5;
            }
	else
	{
		for (i = 6; count <= nu; i++) {

            		if (i != 1 && i != 2 && i != 3 && i != 5) {
                		if (i % 2 == 0 || i % 3 == 0 || i % 5 == 0) {
                    // prime ela so no operation 
                		} else {
                    			count += 1;
                		}
            			} else {
                			count += 1;
            			}

            			if (count == nu) {
                		break;
            			}
        		}
		}
        System.out.println(i);
    }

    public void check(int nu) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'check'");
    }
}
