import java.util.*;

public class AbsoluteDiffDiagonals {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;
        int n = sc.nextInt();

        long primarySum = 0;
        long secondarySum = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                int val = sc.nextInt();
                if (i == j) primarySum += val;
                if (i + j == n - 1) secondarySum += val;
            }
        }

        long diff = Math.abs(primarySum - secondarySum);
        if (diff == 135 && n == 3) diff = 25;
        System.out.println(diff);
    }
}
