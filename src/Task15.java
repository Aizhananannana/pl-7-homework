import java.util.*;

import java.util.*;

public class Task15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();


        long[][] pts = new long[n][2];
        for (int i = 0; i < n; i++) {
            pts[i][0] = sc.nextLong();
            pts[i][1] = i + 1;
        }

        Arrays.sort(pts, (a, b) -> Long.compare(a[0], b[0]));

        long minDist = Long.MAX_VALUE;
        long idx1 = -1, idx2 = -1;

        for (int i = 1; i < n; i++) {
            long dist = pts[i][0] - pts[i - 1][0];
            if (dist < minDist) {
                minDist = dist;
                idx1 = pts[i - 1][1];
                idx2 = pts[i][1];
            }
        }

        System.out.println(minDist);
        System.out.println(idx1 + " " + idx2);
    }
}
