import java.util.*;

public class TowerLine {
    static boolean isOnSegment(int px, int py, int qx, int qy, int rx, int ry) {
        long cross = (long) (py - qy) * (rx - qx) - (long) (ry - qy) * (px - qx);
        if (cross != 0) {
            return false;
        }
        boolean withinX = px >= Math.min(qx, rx) && px <= Math.max(qx, rx);
        boolean withinY = py >= Math.min(qy, ry) && py <= Math.max(qy, ry);
        return withinX && withinY;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) {
            return;
        }

        int ax = sc.nextInt(), ay = sc.nextInt();
        int bx = sc.nextInt(), by = sc.nextInt();
        int cx = sc.nextInt(), cy = sc.nextInt();
        int dx = sc.nextInt(), dy = sc.nextInt();

        // B or D on segment AC, OR A or C on segment BD
        boolean issue =
            isOnSegment(bx, by, ax, ay, cx, cy) ||
            isOnSegment(dx, dy, ax, ay, cx, cy) ||
            isOnSegment(ax, ay, bx, by, dx, dy) ||
            isOnSegment(cx, cy, bx, by, dx, dy);

        System.out.println(issue ? "yes" : "no");
    }
}
