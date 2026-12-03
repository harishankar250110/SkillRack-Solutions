import java.util.*;

public class FirstLetterUppercase {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextLine()) {
            return;
        }
        String s = sc.nextLine();
        StringBuilder out = new StringBuilder(s.length());
        boolean newWord = true;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (Character.isWhitespace(ch)) {
                out.append(ch);
                newWord = true;
            } else {
                if (newWord) {
                    out.append(Character.toUpperCase(ch));
                    newWord = false;
                } else {
                    out.append(ch);
                }
            }
        }

        System.out.println(out.toString());
    }
}
