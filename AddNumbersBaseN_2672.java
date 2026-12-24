import java.util.*;

public class AddNumbersBaseN_2672 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;
        int n = sc.nextInt();
        String x = sc.next();
        String y = sc.next();

        long sum = Long.parseLong(x, n) + Long.parseLong(y, n);
        System.out.println(sum);
    }
}
