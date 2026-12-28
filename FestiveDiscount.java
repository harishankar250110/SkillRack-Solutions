import java.util.*;

public class FestiveDiscount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextDouble()) {
            return;
        }

        double amount = sc.nextDouble();
        double discountPercent;

        if (amount < 2000) {
            discountPercent = 5.0;
        } else if (amount < 5000) {
            discountPercent = 25.0;
        } else if (amount < 10000) {
            discountPercent = 35.0;
        } else {
            discountPercent = 50.0;
        }

        double payable = amount - (amount * discountPercent / 100.0);
        System.out.printf("%.2f%n", payable);
    }
}
