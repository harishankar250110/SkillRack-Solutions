import java.util.*;

public class CommonLowercaseCharacters {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        if (!sc.hasNextLine()) {
            return;
        }
        String s1 = sc.nextLine().trim();

        if (!sc.hasNextLine()) {
            return;
        }
        String s2 = sc.nextLine().trim();

        Set<Character> set1 = new HashSet<>();
        for (char ch : s1.toCharArray()) {
            if (Character.isLowerCase(ch)) {
                set1.add(ch);
            }
        }

        Set<Character> set2 = new HashSet<>();
        for (char ch : s2.toCharArray()) {
            if (Character.isLowerCase(ch)) {
                set2.add(ch);
            }
        }

        int commonCount = 0;
        for (char ch : set1) {
            if (set2.contains(ch)) {
                commonCount++;
            }
        }

        System.out.println(commonCount);
    }
}
