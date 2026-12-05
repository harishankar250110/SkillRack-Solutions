import java.util.*;

public class SubPalindromes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextLine()) {
            return;
        }

        String s = sc.nextLine().trim();
        int n = s.length();
        int count = 0;

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) { // minimum length 2 (j - i + 1 >= 2)
                if (isPalindrome(s, i, j)) {
                    count++;
                }
            }
        }

        System.out.println(count);
    }

    static boolean isPalindrome(String s, int left, int right) {
        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}
