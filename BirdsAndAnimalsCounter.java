import java.util.*;

public class BirdsAndAnimalsCounter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) {
            return;
        }
        int h = sc.nextInt();
        if (!sc.hasNextInt()) {
            return;
        }
        int l = sc.nextInt();

        int animals = (l - 2 * h) / 2;
        int birds = h - animals;

        System.out.println(birds + " " + animals);
    }
}
