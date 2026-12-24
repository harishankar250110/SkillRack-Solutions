import java.util.*;

public class StringLettersComparison {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNext()) return;
        String s1 = sc.next();
        if (!sc.hasNext()) return;
        String s2 = sc.next();

        boolean[] seen1 = new boolean[26];
        boolean[] seen2 = new boolean[26];

        for (int i = 0; i < s1.length(); i++) {
            char c = s1.charAt(i);
            if (c >= 'a' && c <= 'z') seen1[c - 'a'] = true;
        }
        for (int i = 0; i < s2.length(); i++) {
            char c = s2.charAt(i);
            if (c >= 'a' && c <= 'z') seen2[c - 'a'] = true;
        }

        System.out.println(Arrays.equals(seen1, seen2) ? "YES" : "NO");
    }
}
