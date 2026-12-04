import java.util.*;

public class AlternateUppercase {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextLine()) {
            return;
        }

        String line = sc.nextLine();
        StringBuilder result = new StringBuilder();
        int posInWord = 0;

        for (int i = 0; i < line.length(); i++) {
            char ch = line.charAt(i);
            if (ch == ' ') {
                result.append(ch);
                posInWord = 0;
            } else {
                if (posInWord % 2 == 0) {
                    result.append(Character.toUpperCase(ch));
                } else {
                    result.append(Character.toLowerCase(ch));
                }
                posInWord++;
            }
        }

        System.out.println(result.toString());
        sc.close();
    }
}
