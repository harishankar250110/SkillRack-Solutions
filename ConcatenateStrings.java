import java.util.*;

public class ConcatenateStrings {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNext()) {
            return;
        }

        String s1 = sc.next();
        String s2 = sc.next();

        if (s1.compareTo(s2) <= 0) {
            System.out.println(s1 + s2);
        } else {
            System.out.println(s2 + s1);
        }

        sc.close();
    }
}
