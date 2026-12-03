import java.util.*;

public class Task4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.US); // Для корректного чтения точки в дробных числах
        int n = sc.nextInt();
        int count = 0;
        double sum = 0.0;

        for (int i = 0; i < n; i++) {
            double num = sc.nextDouble();
            if (num < 0) {
                count++;
                sum += num;
            }
        }
        System.out.printf(Locale.US, "%d %.2f\n", count, sum);
    }
}
