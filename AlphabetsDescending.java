import java.util.*;

public class AlphabetsDescending {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNext()) {
            return;
        }
        String s = sc.next().trim();

        Set<Character> uniqueChars = new HashSet<>();
        for (int i = 0; i < s.length(); i++) {
            uniqueChars.add(s.charAt(i));
        }

        char[] chars = new char[uniqueChars.size()];
        int idx = 0;
        for (char ch : uniqueChars) {
            chars[idx++] = ch;
        }

        Arrays.sort(chars);

        StringBuilder out = new StringBuilder(chars.length);
        for (int i = chars.length - 1; i >= 0; i--) {
            out.append(chars[i]);
        }

        System.out.println(out.toString());
    }
}
