import java.util.*;

public class ArithmeticProgression {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextLong()) {
            return;
        }
        long a = sc.nextLong();
        long b = sc.nextLong();
        long c = sc.nextLong();
        long n = sc.nextLong();

        long d = b - a;
        long nthTerm = a + (n - 1) * d;

        System.out.println(nthTerm);
    }
}
