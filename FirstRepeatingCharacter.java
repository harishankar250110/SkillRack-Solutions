import java.util.*;

public class FirstRepeatingCharacter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextLine()) return;
        String s = sc.nextLine();

        Set<Character> seen = new HashSet<>();
        for (int i = s.length() - 1; i >= 0; i--) {
            char c = s.charAt(i);
            if (seen.contains(c)) {
                System.out.println(c);
                return;
            }
            seen.add(c);
        }
    }
}
