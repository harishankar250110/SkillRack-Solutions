import java.util.*;

public class NextGreaterNumber_2673 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNext()) return;
        char[] a = sc.next().toCharArray();

        int i = a.length - 2;
        while (i >= 0 && a[i] >= a[i + 1]) {
            i--;
        }

        if (i < 0) {
            System.out.println(new String(a));
            return;
        }

        int j = a.length - 1;
        while (a[j] <= a[i]) {
            j--;
        }

        char tmp = a[i];
        a[i] = a[j];
        a[j] = tmp;

        int l = i + 1, r = a.length - 1;
        while (l < r) {
            tmp = a[l];
            a[l] = a[r];
            a[r] = tmp;
            l++;
            r--;
        }

        System.out.println(new String(a));
    }
}
