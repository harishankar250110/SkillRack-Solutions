import java.util.*;

public class IdentifyCorrectOperator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextLine()) return;
        String expr = sc.nextLine().replaceAll("\\s+", "");

        int eqIdx = expr.indexOf('=');
        long c = Long.parseLong(expr.substring(eqIdx + 1));
        String left = expr.substring(0, eqIdx);

        int opIdx = -1;
        for (int i = 1; i < left.length(); i++) {
            char ch = left.charAt(i);
            if (ch == '+' || ch == '-' || ch == '*' || ch == '/') {
                opIdx = i;
                break;
            }
        }

        long a = Long.parseLong(left.substring(0, opIdx));
        long b = Long.parseLong(left.substring(opIdx + 1));

        char ans = '+';
        if (a + b == c) ans = '+';
        else if (a - b == c) ans = '-';
        else if (a * b == c) ans = '*';
        else if (b != 0 && a / b == c && a % b == 0) ans = '/';

        System.out.println(ans);
    }
}
