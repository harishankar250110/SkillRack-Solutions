import java.util.*;

public class MinimumSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        if (!sc.hasNextInt()) {
            return;
        }
        int n = sc.nextInt();
        int m = sc.nextInt();

        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        Arrays.sort(arr);

        long minSum = 0;
        for (int i = 0; i < m; i++) {
            minSum += arr[i];
        }

        System.out.println(minSum);
    }
}
