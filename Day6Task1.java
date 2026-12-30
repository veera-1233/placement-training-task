import java.util.Locale;
import java.util.Scanner;

public class Day6Task1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] sales = new int[n];
        long sum = 0;

        for (int i = 0; i < n; i++) {
            sales[i] = sc.nextInt();
            sum += sales[i];
        }

        double avg = (double) sum / n;
        int count = 0;
        long aboveAvgSum = 0;

        for (int sale : sales) {
            if (sale > avg) {
                count++;
                aboveAvgSum += sale;
            }
        }

        System.out.printf(Locale.US, "%.2f %d %d%n", avg, count, aboveAvgSum);
        sc.close();
    }
}
