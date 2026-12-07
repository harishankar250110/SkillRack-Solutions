import java.util.*;

public class FuelEfficient {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) {
            return;
        }

        int n = sc.nextInt();
        int bestCar = 1;
        double maxMileage = -1.0;

        for (int i = 1; i <= n; i++) {
            double fuel = sc.nextDouble();
            double distance = sc.nextDouble();

            double mileage = (fuel > 0) ? (distance / fuel) : 0.0;
            if (mileage > maxMileage) {
                maxMileage = mileage;
                bestCar = i;
            }
        }

        System.out.println(bestCar);
        sc.close();
    }
}
