import java.util.*;

public class FirstRepeatingCharacterFinder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();

        boolean[] seen = new boolean[256];
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (seen[ch]) {
                System.out.println(ch);
                break;
            }
            seen[ch] = true;
        }

        sc.close();
    }
}
