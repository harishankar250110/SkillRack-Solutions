import java.util.*;

public class DistinctElementsCount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        if (!sc.hasNextInt()) {
            return;
        }
        int l1 = sc.nextInt();
        int l2 = sc.nextInt();

        int[] arr1 = new int[l1];
        Set<Integer> set1 = new HashSet<>();
        for (int i = 0; i < l1; i++) {
            arr1[i] = sc.nextInt();
            set1.add(arr1[i]);
        }

        int[] arr2 = new int[l2];
        Set<Integer> set2 = new HashSet<>();
        for (int i = 0; i < l2; i++) {
            arr2[i] = sc.nextInt();
            set2.add(arr2[i]);
        }

        Set<Integer> onlyInFirst = new HashSet<>();
        for (int x : arr1) {
            if (!set2.contains(x)) {
                onlyInFirst.add(x);
            }
        }

        Set<Integer> onlyInSecond = new HashSet<>();
        for (int x : arr2) {
            if (!set1.contains(x)) {
                onlyInSecond.add(x);
            }
        }

        System.out.println(onlyInFirst.size() + onlyInSecond.size());
    }
}
