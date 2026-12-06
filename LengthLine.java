import java.util.*;

public class LengthLine {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        if (!sc.hasNextDouble()) {
            return;
        }
        double x1 = sc.nextDouble();
        double y1 = sc.nextDouble();

        if (!sc.hasNextDouble()) {
            return;
        }
        double x2 = sc.nextDouble();
        double y2 = sc.nextDouble();

        double dx = x2 - x1;
        double dy = y2 - y1;
        double length = Math.hypot(dx, dy);

        System.out.printf("%.2f%n", length);
    }
}
