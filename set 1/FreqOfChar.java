import java.util.Scanner;

public class FreqOfChar {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String input = scanner.next();
        scanner.close();

        int[] freq = new int[26]; // Array to store character frequencies

        // Count frequency of each character
        for (int i = 0; i < input.length(); i++) {
            freq[input.charAt(i) - 'a']++;
        }

        int maxFreq = 0, totalFreq = 0;
        for (int i = 0; i < 26; i++) {
            if (freq[i] > 0) {
                totalFreq += freq[i];
                if (freq[i] > maxFreq) {
                    maxFreq = freq[i];
                }
            }
        }

        // Check the condition
        if (maxFreq == totalFreq - maxFreq) {
            System.out.println("True");
        } else {
            System.out.println("False");
        }
    }
}
