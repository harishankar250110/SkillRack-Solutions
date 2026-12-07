import java.util.*;

public class HighestDiscount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) {
            return;
        }

        int n = sc.nextInt();
        String leftOutItem = "";
        double minSavings = Double.POSITIVE_INFINITY;

        for (int i = 0; i < n; i++) {
            String itemName = sc.next();
            double price = sc.nextDouble();
            double discount = sc.nextDouble();

            double savings = (price * discount) / 100.0;

            if (savings < minSavings) {
                minSavings = savings;
                leftOutItem = itemName;
            }
        }

        System.out.println(leftOutItem);
        sc.close();
    }
}
