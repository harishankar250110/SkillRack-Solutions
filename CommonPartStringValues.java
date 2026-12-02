import java.util.*;

public class CommonPartStringValues {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNext()) return;
        String s1 = sc.next();
        if (!sc.hasNext()) return;
        String s2 = sc.next();

        int maxOverlap = Math.min(s1.length(), s2.length());
        for (int len = maxOverlap; len >= 1; len--) {
            String suffix = s1.substring(s1.length() - len);
            String prefix = s2.substring(0, len);
            if (suffix.equals(prefix)) {
                System.out.println(suffix);
                break;
            }
        }
    }
}
