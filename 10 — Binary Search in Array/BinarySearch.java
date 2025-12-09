import java.util.Arrays;
import java.util.Scanner;

public class BinarySearch {

    static int binarySearch(int[] a, int x) {
        int l = 0, r = a.length - 1;

        while (l <= r) {
            int mid = (l + r) / 2;

            if (a[mid] == x) return mid;
            else if (a[mid] < x) l = mid + 1;
            else r = mid - 1;
        }
        return -1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("n: ");
        int n = sc.nextInt();

        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        Arrays.sort(a);

        System.out.print("Search element: ");
        int x = sc.nextInt();

        int pos = binarySearch(a, x);
        if (pos == -1) System.out.println("Not found");
        else System.out.println("Found at index: " + pos);
    }
}
