import java.util.*;

public class AddReversedNumbers {
    private static int reverseInt(int n) {
        int rev = 0;
        while (n > 0) {
            rev = rev * 10 + (n % 10);
            n /= 10;
        }
        return rev;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) {
            return;
        }

        int x = sc.nextInt();
        int y = sc.nextInt();

        int revX = reverseInt(x);
        int revY = reverseInt(y);
        int sum = revX + revY;
        int result = reverseInt(sum);

        System.out.println(result);
    }
}
