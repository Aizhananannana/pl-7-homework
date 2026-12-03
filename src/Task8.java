import java.util.*;

public class Task8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        int minNew = Integer.MAX_VALUE;

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
            if (arr[i] < minNew) minNew = arr[i];
        }

        int originalMin = minNew / 2;
        for (int i = 0; i < n; i++) {
            System.out.print((arr[i] - originalMin) + (i < n - 1 ? " " : ""));
        }
    }
}
