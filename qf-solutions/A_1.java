import java.util.Scanner;

public class A_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int n = sc.nextInt();
        sc.close();
        System.out.println(2 * (int) Math.ceil((double)(n - b)/(b - a)) + 1);
    }
}
