import java.util.*;

public class MatrixDiagonalsSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;
        int n = sc.nextInt();

        long sum = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                int val = sc.nextInt();
                if (i == j || i + j == n - 1) {
                    sum += val;
                }
            }
        }

        System.out.println(sum);
    }
}
