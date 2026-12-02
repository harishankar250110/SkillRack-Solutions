import java.util.*;

public class MissingOperatorSolver {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextLine()) {
            return;
        }
        String expr = sc.nextLine().trim();

        char[] ops = {'+', '-', '*', '/'};
        int opIndex = -1;
        char givenOp = ' ';

        for (int i = 0; i < expr.length(); i++) {
            char ch = expr.charAt(i);
            for (char op : ops) {
                if (ch == op) {
                    opIndex = i;
                    givenOp = ch;
                    break;
                }
            }
            if (opIndex != -1) {
                break;
            }
        }

        int eqIndex = expr.indexOf('=');
        if (opIndex == -1 || eqIndex == -1 || eqIndex <= opIndex) {
            return;
        }

        long a = Long.parseLong(expr.substring(0, opIndex).trim());
        long b = Long.parseLong(expr.substring(opIndex + 1, eqIndex).trim());
        long c = Long.parseLong(expr.substring(eqIndex + 1).trim());

        if (a + b == c) {
            System.out.println("+");
        } else if (a - b == c) {
            System.out.println("-");
        } else if (a * b == c) {
            System.out.println("*");
        } else if (b != 0 && a % b == 0 && a / b == c) {
            System.out.println("/");
        }
    }
}
