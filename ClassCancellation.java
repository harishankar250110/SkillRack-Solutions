import java.util.*;

public class ClassCancellation {
    private static int toMinutes(String timeStr) {
        String[] parts = timeStr.trim().split(":");
        int hours = Integer.parseInt(parts[0]);
        int minutes = Integer.parseInt(parts[1]);
        return hours * 60 + minutes;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        if (!sc.hasNextInt()) {
            return;
        }
        int n = sc.nextInt();
        int m = sc.nextInt();

        if (!sc.hasNext()) {
            return;
        }
        int startMinutes = toMinutes(sc.next());

        int onTimeCount = 0;
        for (int i = 0; i < n; i++) {
            if (!sc.hasNext()) {
                break;
            }
            int arrivalMinutes = toMinutes(sc.next());
            if (arrivalMinutes <= startMinutes) {
                onTimeCount++;
            }
        }

        if (onTimeCount >= m) {
            System.out.println("No");
        } else {
            System.out.println("Yes");
        }
    }
}
