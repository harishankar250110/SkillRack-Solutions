import java.math.BigInteger;
import java.util.*;

public class IncorrectKeyboard {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        if (!sc.hasNext()) {
            return;
        }
        String w = sc.next().trim();

        BigInteger count = BigInteger.ONE;
        BigInteger two = BigInteger.valueOf(2);

        for (int i = 0; i < w.length(); i++) {
            char ch = w.charAt(i);
            if (ch == 'T' || ch == 'D' || ch == 'L' || ch == 'F') {
                count = count.multiply(two);
            }
        }

        System.out.println(count);
    }
}
