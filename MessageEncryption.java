import java.util.*;

public class MessageEncryption {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextLine()) {
            return;
        }
        String m = sc.nextLine().trim();
        if (!sc.hasNextInt()) {
            return;
        }
        int c = sc.nextInt();

        int rows = m.length() / c;
        char[][] grid = new char[rows][c];
        int idx = 0;

        // Reconstruct row-wise alternating left-to-right and right-to-left
        for (int r = 0; r < rows; r++) {
            if (r % 2 == 0) {
                for (int col = 0; col < c; col++) {
                    grid[r][col] = m.charAt(idx++);
                }
            } else {
                for (int col = c - 1; col >= 0; col--) {
                    grid[r][col] = m.charAt(idx++);
                }
            }
        }

        // Read column-wise from top to bottom to get the original message
        StringBuilder sb = new StringBuilder();
        for (int col = 0; col < c; col++) {
            for (int r = 0; r < rows; r++) {
                sb.append(grid[r][col]);
            }
        }

        System.out.println(sb.toString());
    }
}
