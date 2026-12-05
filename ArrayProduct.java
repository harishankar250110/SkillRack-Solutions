import java.util.*;

public class ArrayProduct {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextLine()) {
            return;
        }

        String line = sc.nextLine().trim();
        if (line.isEmpty()) {
            return;
        }

        String[] parts = line.split("\\s+");
        int n = parts.length;
        long[] arr = new long[n];
        long totalProduct = 1;

        for (int i = 0; i < n; i++) {
            arr[i] = Long.parseLong(parts[i]);
            totalProduct *= arr[i];
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            if (i > 0) {
                sb.append(" ");
            }
            sb.append(totalProduct / arr[i]);
        }

        System.out.println(sb.toString());
    }
}
