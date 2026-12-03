import java.util.*;

public class Task2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        List<String> words = new ArrayList<>();
        int count = 0;

        for (int i = 0; i < n; i++) {
            String w = sc.next();
            words.add(w);
            if (w.startsWith("A")) {
                count++;
            }
        }
        System.out.println(count);
    }
}
