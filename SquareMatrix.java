import java.util.*;

public class SquareMatrix {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) {
            return;
        }

        int n = sc.nextInt();
        int[][] matrix = new int[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }

        int cornerSum = matrix[0][0]
                + matrix[0][n - 1]
                + matrix[n - 1][0]
                + matrix[n - 1][n - 1];

        System.out.println(cornerSum);
        sc.close();
    }
}
