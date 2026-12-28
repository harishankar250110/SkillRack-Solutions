import java.util.*;

public class CountryCapital {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) {
            return;
        }

        int n = sc.nextInt();
        Map<String, String> capitals = new HashMap<>();

        for (int i = 0; i < n; i++) {
            String country = sc.next();
            String capital = sc.next();
            capitals.put(country, capital);
        }

        String query = sc.next();
        System.out.println(capitals.getOrDefault(query, "NONE"));
    }
}
