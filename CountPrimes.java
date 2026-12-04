import java.util.*;

public class CountPrimes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) {
            return;
        }

        int n1 = sc.nextInt();
        int n2 = sc.nextInt();
        int count = 0;

        for (int num = n1; num <= n2; num++) {
            if (isPrime(num)) {
                count++;
            }
        }

        System.out.println(count);
        sc.close();
    }

    private static boolean isPrime(int num) {
        if (num < 2) {
            return false;
        }
        if (num == 2) {
            return true;
        }
        if (num % 2 == 0) {
            return false;
        }
        for (int i = 3; i * i <= num; i += 2) {
            if (num % i == 0) {
                return false;
            }
        }
        return true;
    }
}
