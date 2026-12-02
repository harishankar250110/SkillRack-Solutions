import java.util.*;

public class AverageSpeedCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextLine()) {
            return;
        }
        String line = sc.nextLine().trim();
        if (line.isEmpty()) {
            return;
        }

        double totalDistance = 0.0;
        double totalTime = 0.0;

        String[] parts = line.split("\\s+");
        for (String part : parts) {
            String[] pair = part.split("@");
            if (pair.length == 2) {
                totalDistance += Double.parseDouble(pair[0]);
                totalTime += Double.parseDouble(pair[1]);
            }
        }

        if (totalTime == 0.0) {
            System.out.println("0.00 kmph");
            return;
        }

        double avgSpeed = totalDistance / totalTime;
        System.out.printf("%.2f kmph%n", avgSpeed);
    }
}
