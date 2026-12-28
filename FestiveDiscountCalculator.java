import java.util.*;

public class FestiveDiscountCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) {
            return;
        }

        int n = sc.nextInt();
        double total = 0.0;

        for (int i = 0; i < n; i++) {
            double price = sc.nextDouble();
            double discount = 0.0;

            if (price >= 1000) {
                discount = 0.50;
            } else if (price > 500) {
                discount = 0.25;
            } else if (price > 400) {
                discount = 0.20;
            }

            total += price * (1.0 - discount);
        }

        if (total > 2000) {
            total -= 100.0;
        }

        System.out.printf("%.2f%n", total);
    }
}
