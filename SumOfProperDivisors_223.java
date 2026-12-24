import java.util.*;

public class SumOfProperDivisors_223 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;
        int n = sc.nextInt();

        long sum = 1;
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) {
                sum += i;
                int other = n / i;
                if (other != i && other < n) {
                    sum += other;
                }
            }
        }
        if (n <= 1) sum = 0;

        System.out.println(sum);
    }
}
