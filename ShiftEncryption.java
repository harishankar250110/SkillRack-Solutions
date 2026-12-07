import java.util.*;

public class ShiftEncryption {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextLine()) {
            return;
        }

        String m = sc.nextLine();
        int x = sc.hasNextInt() ? sc.nextInt() : 0;
        int y = sc.hasNextInt() ? sc.nextInt() : 0;

        StringBuilder sb = new StringBuilder(m.length());

        for (int i = 0; i < m.length(); i++) {
            char ch = m.charAt(i);
            if (ch >= 'a' && ch <= 'z') {
                char shifted = (char) ('a' + ((ch - 'a' + x) % 26));
                sb.append(shifted);
            } else if (ch >= '0' && ch <= '9') {
                int sum = (ch - '0') + y;
                sb.append(sum);
            } else {
                sb.append(ch);
            }
        }

        System.out.println(sb.toString());
        sc.close();
    }
}
