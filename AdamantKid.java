import java.util.*;

public class AdamantKid {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNext()) {
            return;
        }

        String s = sc.next();
        long x = sc.hasNextLong() ? sc.nextLong() : 0L;
        long y = sc.hasNextLong() ? sc.nextLong() : 0L;
        sc.close();

        int len = s.length();
        int idxX = (int) (((x - 1) % len + len) % len);
        int idxY = (int) (((y - 1) % len + len) % len);

        if (s.charAt(idxX) == s.charAt(idxY)) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }
    }
}
