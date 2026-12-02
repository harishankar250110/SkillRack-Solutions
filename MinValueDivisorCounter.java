import java.util.*;

public class MinValueDivisorCounter{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) {
            return;
        }
        int n = sc.nextInt();
        if (n <= 0) {
            System.out.println(0);
            return;
        }

        long minVal = Long.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            if (!sc.hasNextLong()) {
                return;
            }
            long val = sc.nextLong();
            if (val < minVal) {
                minVal = val;
            }
        }

        int count = 0;
        for (long d = 2; d <= minVal; d++) {
            if (minVal % d == 0) {
                count++;
            }
        }

        System.out.println(count);
    }
}
