import java.util.*;

public class FirstRepeatingCharacterFinder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (s.indexOf(ch, i + 1) != -1) {
                System.out.println(ch);
                break;
            }
        }

        sc.close();
    }
}
