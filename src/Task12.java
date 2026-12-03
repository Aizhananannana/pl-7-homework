import java.util.*;

public class Task12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        List<Integer> odd = new ArrayList<>();
        List<Integer> even = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            int x = sc.nextInt();
            if (x % 2 != 0) odd.add(x);
            else even.add(x);
        }

        Collections.sort(odd);
        even.sort(Collections.reverseOrder());

        List<Integer> res = new ArrayList<>(odd);
        res.addAll(even);

        for (int i = 0; i < res.size(); i++) {
            System.out.print(res.get(i) + (i < res.size() - 1 ? " " : ""));
        }
    }
}
