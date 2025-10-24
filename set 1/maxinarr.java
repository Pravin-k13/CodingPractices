import java.util.*;

class maxinarr {
    public static void main(String arg[]) {
        Scanner og = new Scanner(System.in);
        int size = og.nextInt();
        int max;
        int[] arr = new int[size];

        for (int i = 0; i < size; i++) {
            arr[i] = og.nextInt();
        }
        int lar = 0;
        for (int i = 0; i < size; i++) {
            if (lar < arr[i]) {
                // max=arr[j];
                // arr[i]=arr[j];
                // arr[j]=max;
                lar = arr[i];
            }
        }
        for (int i = 0; i < size; i++) {
            System.out.print(arr[i] + "\t");
        }
        System.out.println(lar + "\t");
        System.out.println("---------");

        BB(arr);
        for(int i=0;i<arr.length;i++)
        {
            System.out.print(arr[i]+" ");
        }
        System.out.println();
        System.out.println(arr[size-2]);

    }

    static int[] BB(int[] arr) {
        int tempx;
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr.length-i-1; j++) {
                if (arr[j] > arr[j+1]) {
                     tempx = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = tempx;
                }
            }
        }

        return arr;
    }
}