import java.util.*;

public class LetterOperatorCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextLine()) {
            return;
        }
        String s = sc.nextLine().trim();

        int opIndex = -1;
        char op = 0;

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == 'A' || c == 'a' ||
                c == 'S' || c == 's' ||
                c == 'M' || c == 'm' ||
                c == 'D' || c == 'd') {
                opIndex = i;
                op = Character.toUpperCase(c);
                break;
            }
        }

        if (opIndex == -1) {
            return;
        }

        long left = Long.parseLong(s.substring(0, opIndex));
        long right = Long.parseLong(s.substring(opIndex + 1));
        long result = 0;

        switch (op) {
            case 'A':
                result = left + right;
                break;
            case 'S':
                result = left - right;
                break;
            case 'M':
                result = left * right;
                break;
            case 'D':
                result = left / right;
                break;
        }

        System.out.println(result);
    }
}
