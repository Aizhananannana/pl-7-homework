import java.util.*;

public class Task7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Set<Integer> unique = new LinkedHashSet<>();

        for (int i = 0; i < n; i++) {
            unique.add(sc.nextInt());
        }

        List<Integer> res = new ArrayList<>(unique);
        for (int i = 0; i < res.size(); i++) {
            System.out.print(res.get(i) + (i < res.size() - 1 ? " " : ""));
        }
    }
}
