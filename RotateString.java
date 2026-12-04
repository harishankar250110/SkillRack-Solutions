import java.util.*;

public class RotateString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNext()) {
            return;
        }

        String s = sc.next();
        int n = sc.nextInt();
        int len = s.length();

        n = n % len;
        String rotated = s.substring(len - n) + s.substring(0, len - n);

        System.out.println(rotated);
        sc.close();
    }
}
