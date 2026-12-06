import java.util.*;

public class StrongPasswordCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        if (!sc.hasNext()) {
            System.out.println("INVALID");
            return;
        }

        String p = sc.next().trim();
        int len = p.length();

        if (len < 8 || len > 25) {
            System.out.println("INVALID");
            return;
        }

        int digitCount = 0;
        boolean hasSpecial = false;
        boolean hasUpper = false;
        boolean hasLower = false;

        for (int i = 0; i < len; i++) {
            char ch = p.charAt(i);

            if (Character.isDigit(ch)) {
                digitCount++;
            } else if (Character.isUpperCase(ch)) {
                hasUpper = true;
            } else if (Character.isLowerCase(ch)) {
                hasLower = true;
            } else if (ch == '#' || ch == '!' || ch == '_' || ch == '$' || ch == '@') {
                hasSpecial = true;
            }
        }

        if (hasSpecial && digitCount >= 2 && hasUpper && hasLower) {
            System.out.println("VALID");
        } else {
            System.out.println("INVALID");
        }
    }
}
