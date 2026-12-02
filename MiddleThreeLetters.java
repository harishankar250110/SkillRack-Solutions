import java.util.*;

public class MiddleThreeLetters {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextLine()) return;
        String s = sc.nextLine().trim();

        int mid = s.length() / 2;
        System.out.println(s.substring(mid - 1, mid + 2));
    }
}
