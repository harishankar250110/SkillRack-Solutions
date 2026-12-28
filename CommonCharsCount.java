import java.util.*;

public class CommonCharsCount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNext()) {
            return;
        }

        String s1 = sc.next();
        String s2 = sc.next();

        int[] freq = new int[256];
        for (int i = 0; i < s1.length(); i++) {
            freq[s1.charAt(i)]++;
        }

        int count = 0;
        for (int i = 0; i < s2.length(); i++) {
            char c = s2.charAt(i);
            if (freq[c] > 0) {
                count++;
                freq[c]--;
            }
        }

        System.out.println(count);
    }
}
