// Problem: Calculate net score from dice rolls (Add X for odd, Subtract Y for even)
// Platform: SkillRack
// Language: Java

import java.util.*;

public class  DiceRollNetScore {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Read the first line containing dice roll numbers separated by spaces
        if (!sc.hasNextLine()) {
            return;
        }
        String line = sc.nextLine().trim();

        // Read X (gain for odd) and Y (loss for even)
        int x = sc.nextInt();
        int y = sc.nextInt();

        int net = 0;
        if (!line.isEmpty()) {
            String[] parts = line.split("\\s+");
            for (String part : parts) {
                int roll = Integer.parseInt(part);
                if (roll % 2 != 0) {
                    net += x;
                } else {
                    net -= y;
                }
            }
        }

        System.out.println(net);
    }
}
