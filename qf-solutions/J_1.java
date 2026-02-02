import java.util.*;

public class J_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int[][] paths = new int[n][n];
        int[][] result = new int[n][n];

        for (int i = 0; i < n; i++) {
            String row = sc.next();
            for (int j = 0; j < n; j++) {
                paths[i][j] = row.charAt(j) - '0';
            }
        }
        for (int i = 0; i < paths[0].length; i++) {
            for (int j = i + 1; j < paths[0].length; j++) {
                if (paths[i][j] % 10 == 1) {
                    result[i][j] = 1;
                    for (int u = j + 1; u < n; u++) {
                        paths[i][u] = (paths[i][u] - paths[j][u]) % 10;
                    }
                }
            }
        }
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(result[i][j]);
            }
            System.out.println();
        }
    }
}
