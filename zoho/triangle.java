import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class triangle
{
    public static void main(String[] args) {
        List<List<Integer>> triangle = new ArrayList<>();
        triangle.add(Arrays.asList(2));
        triangle.add(Arrays.asList(3, 4));
        triangle.add(Arrays.asList(6, 5, 7));
        triangle.add(Arrays.asList(4, 1, 8, 3));

        System.out.println("Minimum path sum: " + minimumTotal(triangle));
    }
    static int minimumTotal(List<List<Integer>> triangle)
    {
        int num=0,n=triangle.size();
        int p[]=new int[n];
        for(int i=0;i<triangle.get(n-1).size();i++)
        {
            System.out.println(triangle.get(n-1).get(i));
        }
        return num;
    }
}