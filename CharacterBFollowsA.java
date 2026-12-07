import java.util.*;

public class CharacterBFollowsA {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNext()) {
            return;
        }

        String s = sc.next();
        char a = sc.hasNext() ? sc.next().charAt(0) : '\0';
        char b = sc.hasNext() ? sc.next().charAt(0) : '\0';
        sc.close();

        int count = 0;
        for (int i = 0; i < s.length() - 1; i++) {
            if (s.charAt(i) == a && s.charAt(i + 1) == b) {
                count++;
            }
        }

        System.out.println(count);
    }
}
