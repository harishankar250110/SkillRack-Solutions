import java.util.*;

public class SeriesTeamScore {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        if (!sc.hasNextLine()) {
            return;
        }
        String[] lineA = sc.nextLine().trim().split("\\s+");

        if (!sc.hasNextLine()) {
            return;
        }
        String[] lineB = sc.nextLine().trim().split("\\s+");

        int matches = Math.min(lineA.length, lineB.length);
        int scoreA = 0;
        int scoreB = 0;

        for (int i = 0; i < matches; i++) {
            int goalsA = Integer.parseInt(lineA[i]);
            int goalsB = Integer.parseInt(lineB[i]);

            if (goalsA > goalsB) {
                scoreA += 3;
            } else if (goalsB > goalsA) {
                scoreB += 3;
            } else {
                scoreA += 1;
                scoreB += 1;
            }
        }

        System.out.println(scoreA + " " + scoreB);
    }
}
