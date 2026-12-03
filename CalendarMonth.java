import java.util.*;

public class CalendarMonth {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNext()) {
            return;
        }
        String date = sc.next().trim();
        String[] parts = date.split("-");
        if (parts.length < 2) {
            return;
        }

        int month = Integer.parseInt(parts[1]);
        String[] months = {
            "January", "February", "March", "April",
            "May", "June", "July", "August",
            "September", "October", "November", "December"
        };

        if (month >= 1 && month <= 12) {
            System.out.println(months[month - 1]);
        }
    }
}
