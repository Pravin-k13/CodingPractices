import java.util.*;

public class newnu {
    static int[] arr1 = new int[10]; // Fixed size from 9 to 10

    void check(int nu) {
        switch (nu) {
            case 0:
                arr1[0]++;
                break;
            case 1:
                arr1[1]++;
                break;
            case 2:
                arr1[2]++;
                break;
            case 3:
                arr1[3]++;
                break;
            case 4:
                arr1[4]++;
                break;
            case 5:
                arr1[5]++;
                break;
            case 6:
                arr1[6]++;
                break;
            case 7:
                arr1[7]++;
                break;
            case 8:
                arr1[8]++;
                break;
            case 9:
                arr1[9]++;
                break;
        }
    }

    public static void main(String[] args) {
        Scanner og = new Scanner(System.in);
        int size;
        newnu obj = new newnu();
        size = og.nextInt();
        int[] arr = new int[size];

        for (int i = 0; i < size; i++) {
            arr[i] = og.nextInt();
            int num = arr[i];

            // Extract digits and count occurrences
            while (num > 0) {
                int digit = num % 10;
                obj.check(digit);
                num /= 10;
            }
        }

        int maxCount = 0, mostFrequentDigit = 0;

        // Find the most frequent digit, preferring the largest in case of a tie
        for (int i = 0; i < 10; i++) {
            if (arr1[i] > maxCount || (arr1[i] == maxCount && i > mostFrequentDigit)) {
                maxCount = arr1[i];
                mostFrequentDigit = i;
            }
        }

        System.out.println(mostFrequentDigit);
        og.close();
    }
}
