import java.util.*;

public class FindAMorPM {
    private static boolean isTwoDigits(String s) {
        if (s == null || s.length() != 2) {
            return false;
        }
        return Character.isDigit(s.charAt(0)) && Character.isDigit(s.charAt(1));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNext()) {
            System.out.println("INVALIDINPUT");
            return;
        }

        String time = sc.next().trim();
        sc.close();

        String[] parts = time.split(":", -1);
        if (parts.length != 2 || !isTwoDigits(parts[0]) || !isTwoDigits(parts[1])) {
            System.out.println("INVALIDINPUT");
            return;
        }

        int hh = Integer.parseInt(parts[0]);
        int mm = Integer.parseInt(parts[1]);

        if (hh < 0 || hh > 24 || mm < 0 || mm > 59 || (hh == 24 && mm > 0)) {
            System.out.println("INVALIDINPUT");
            return;
        }

        if (hh == 24 || hh < 12) {
            System.out.println("AM");
        } else {
            System.out.println("PM");
        }
    }
}
