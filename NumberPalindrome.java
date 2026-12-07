import java.util.*;

public class NumberPalindrome {
    private static boolean isPalindrome(long num) {
        long original = num;
        long reversed = 0;
        while (num > 0) {
            reversed = reversed * 10 + (num % 10);
            num /= 10;
        }
        return original == reversed;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextLong()) {
            return;
        }

        long n = sc.nextLong();
        sc.close();

        long candidate = n + 1;
        while (!isPalindrome(candidate)) {
            candidate++;
        }

        System.out.println(candidate);
    }
}
