import java.util.*;

public class LCMandHCF {
    private static long gcd(long a, long b) {
        while (b != 0) {
            long temp = a % b;
            a = b;
            b = temp;
        }
        return a;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextLong()) {
            return;
        }

        long n1 = sc.nextLong();
        long n2 = sc.nextLong();
        sc.close();

        long hcf = gcd(n1, n2);
        long lcm = (n1 / hcf) * n2;
        long diff = lcm - hcf;

        System.out.println(diff);
    }
}
