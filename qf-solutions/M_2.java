import java.util.*;

public class M_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();

            int[] arr = new int[n];
            for (int index = 0; index < n; index++) {
                arr[index] = sc.nextInt();
            }

            int result = 0;
            Map<Integer, Integer> map = new HashMap<>();

            for (int j = n - 2; j > 0; j--) {
                int val = arr[j + 1];
                map.put(val, map.getOrDefault(val, 0) + 1);
                for (int i = 0; i < j; i++) {
                    int target = 2 * arr[j] - arr[i];
                    result += map.getOrDefault(target, 0);
                }
            }
            System.out.println(result);
        }
        sc.close();
    }
}
