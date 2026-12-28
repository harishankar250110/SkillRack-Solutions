import java.util.*;

public class DayOfMonth {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNext()) {
            return;
        }

        String startDay = sc.next().trim().toUpperCase();
        int d = sc.nextInt();

        String[] days = {"MON", "TUE", "WED", "THU", "FRI", "SAT", "SUN"};
        int startIndex = -1;
        for (int i = 0; i < days.length; i++) {
            if (days[i].equals(startDay)) {
                startIndex = i;
                break;
            }
        }

        if (startIndex == -1) {
            return;
        }

        int targetIndex = (startIndex + (d - 1)) % 7;
        System.out.println(days[targetIndex]);
    }
}
