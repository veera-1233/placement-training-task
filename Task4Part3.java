import java.util.Scanner;

public class Task4Part3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] values = new int[n];

        for (int i = 0; i < n; i++) {
            values[i] = sc.nextInt();
        }

        int[] leaders = new int[n];
        int leaderCount = 0;
        if (n > 0) {
            leaders[leaderCount++] = values[n - 1];
        }
        int maxToRight = n > 0 ? values[n - 1] : 0;

        for (int i = n - 2; i >= 0; i--) {
            if (values[i] > maxToRight) {
                leaders[leaderCount++] = values[i];
                maxToRight = values[i];
            }
        }

        StringBuilder output = new StringBuilder();
        for (int i = leaderCount - 1; i >= 0; i--) {
            if (output.length() > 0) {
                output.append(' ');
            }
            output.append(leaders[i]);
        }

        System.out.println(output);
        System.out.println(leaderCount);
    }
}
