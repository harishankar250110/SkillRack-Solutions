import java.util.*;

public class EveryXthCharacterExtractor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        int x = sc.nextInt();

        StringBuilder result = new StringBuilder();
        for (int pos = x; pos <= s.length(); pos += x) {
            result.append(s.charAt(pos - 1));
        }

        System.out.println(result.toString());
        sc.close();
    }
}
