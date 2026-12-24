import java.util.*;

public class ArrangeAlphabetsDescending {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNext()) return;
        String s = sc.next();

        Set<Character> set = new TreeSet<>(Collections.reverseOrder());
        for (char c : s.toCharArray()) {
            set.add(c);
        }

        StringBuilder sb = new StringBuilder();
        for (char c : set) {
            sb.append(c);
        }

        System.out.println(sb.toString());
    }
}
