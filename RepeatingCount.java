import java.util.*;

public class RepeatingCount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Map<Long, Integer> freq = new HashMap<>();

        while (sc.hasNextLong()) {
            long val = sc.nextLong();
            freq.put(val, freq.getOrDefault(val, 0) + 1);
        }
        sc.close();

        long bestVal = 0;
        int maxCount = -1;

        for (Map.Entry<Long, Integer> entry : freq.entrySet()) {
            long val = entry.getKey();
            int count = entry.getValue();

            if (count > maxCount || (count == maxCount && val < bestVal)) {
                maxCount = count;
                bestVal = val;
            }
        }

        System.out.println(bestVal);
    }
}
