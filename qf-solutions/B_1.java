import java.util.*;

public class B_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int d = 710;
        int start = -d * (n / 2);

        for (int i = 0; i < n; i++) {
            int x = start + i * d;
            System.out.println(x);
        }
    }
}
