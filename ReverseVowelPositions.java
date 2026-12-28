import java.util.*;

public class ReverseVowelPositions {
    private static boolean isVowel(char c) {
        char lower = Character.toLowerCase(c);
        return lower == 'a' || lower == 'e' || lower == 'i' || lower == 'o' || lower == 'u';
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNext()) {
            return;
        }

        String s = sc.next();
        String rev = new StringBuilder(s).reverse().toString();
        StringBuilder out = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            if (!isVowel(s.charAt(i))) {
                out.append(rev.charAt(i));
            }
        }

        System.out.println(out.toString());
    }
}
