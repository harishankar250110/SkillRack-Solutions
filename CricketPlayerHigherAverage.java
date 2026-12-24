import java.util.*;

public class CricketPlayerHigherAverage {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextLine()) return;
        String line1 = sc.nextLine().trim();
        if (!sc.hasNextLine()) return;
        String line2 = sc.nextLine().trim();

        String[] p1 = line1.split("\\s+");
        String[] p2 = line2.split("\\s+");

        long sum1 = 0, sum2 = 0;
        int n1 = p1.length, n2 = p2.length;

        for (String s : p1) {
            if (s.isEmpty()) continue;
            int v = Integer.parseInt(s);
            if (v < 0) {
                System.out.println("INVALIDINPUT");
                return;
            }
            sum1 += v;
        }

        for (String s : p2) {
            if (s.isEmpty()) continue;
            int v = Integer.parseInt(s);
            if (v < 0) {
                System.out.println("INVALIDINPUT");
                return;
            }
            sum2 += v;
        }

        long left = sum1 * n2;
        long right = sum2 * n1;

        if (left > right) {
            System.out.println(sum1);
        } else if (right > left) {
            System.out.println(sum2);
        } else {
            System.out.println(Math.max(sum1, sum2));
        }
    }
}
