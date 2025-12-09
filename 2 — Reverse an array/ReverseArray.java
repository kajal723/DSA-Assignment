import java.util.Arrays;
import java.util.Scanner;

public class ReverseArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("n: ");
        int n = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        // iterative reverse
        for (int i = 0; i < n/2; i++) {
            int t = a[i]; a[i] = a[n-1-i]; a[n-1-i] = t;
        }
        System.out.println("Reversed: " + Arrays.toString(a));
        sc.close();
    }
}
