import java.util.*;

public class Differenclengthrectangles {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextDouble()) {
            return;
        }
        double alenCost = sc.nextDouble();
        double timCost = sc.nextDouble();
        double alenWidth = sc.nextDouble();
        double timWidth = sc.nextDouble();

        double alenLength = (alenCost / 5.0) / alenWidth;
        double timLength = (timCost / 5.0) / timWidth;
        double diff = Math.abs(alenLength - timLength);

        System.out.printf("%.2f%n", diff);
    }
}
