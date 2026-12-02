import java.util.*;

public class  RupeesToPaiseConverter{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextDouble()) {
            return;
        }
        double rupees = sc.nextDouble();
        long paise = Math.round(rupees * 100.0);
        System.out.println(paise);
    }
}
