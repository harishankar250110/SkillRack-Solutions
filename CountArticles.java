import java.util.*;

public class CountArticles {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextLine()) {
            return;
        }

        String s = sc.nextLine().trim();
        if (s.isEmpty()) {
            System.out.println(0);
            return;
        }

        String[] tokens = s.split("\\s+");
        int count = 0;

        for (String token : tokens) {
            // Strip leading/trailing punctuation if any, then lowercase
            String cleaned = token.replaceAll("^[^a-zA-Z]+|[^a-zA-Z]+$", "").toLowerCase(Locale.ROOT);
            if (cleaned.equals("a") || cleaned.equals("an") || cleaned.equals("the")) {
                count++;
            }
        }

        System.out.println(count);
    }
}
