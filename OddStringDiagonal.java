import java.util.*;

public class OddStringDiagonal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNext()) {
            return;
        }
        String s = sc.next();
        int l = s.length();

        for (int i = 0; i < l; i++) {
            StringBuilder row = new StringBuilder();
            for (int j = 0; j < l; j++) {
                if (i == j) {
                    row.append(s.charAt(i));
                } else if (i + j == l - 1) {
                    row.append(s.charAt(j));
                } else {
                    row.append(' ');
                }
            }
            System.out.println(row.toString());
        }
    }
}
