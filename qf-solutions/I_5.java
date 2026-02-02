import java.util.*;

public class I_5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int minXL = Integer.MAX_VALUE;
        int maxXR = Integer.MIN_VALUE;
        int minYL = Integer.MAX_VALUE;
        int maxYR = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {
            int x = sc.nextInt();
            int y = sc.nextInt();
            int h = sc.nextInt();

            minXL = Math.min(minXL, x - h);
            maxXR = Math.max(maxXR, x + h);
            minYL = Math.min(minYL, y - h);
            maxYR = Math.max(maxYR, y + h);
        }
        sc.close();

        int side = Math.max(maxXR - minXL, maxYR - minYL);

        int h = (side + 1) / 2;

        int x = minXL + h;
        int y = minYL + h;

        System.out.println(x + " " + y + " " + h);
    }
}
