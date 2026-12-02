import java.util.*;

public class FirstRepeatingCharacter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextLine()) return;
        String s = sc.nextLine();

        Set<Character> seen = new HashSet<>();
        char lastRepeating = '\0';

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (seen.contains(c)) {
                lastRepeating = c;
            } else {
                seen.add(c);
            }
        }

        if (lastRepeating != '\0') {
            System.out.println(lastRepeating);
        }
    }
}
