import java.util.Scanner;

public class ShipPackagesWithinDays {
    private static long minCapacity(int[] weights, int days) {
        long low = 0;
        long high = 0;
        for (int weight : weights) {
            low = Math.max(low, weight);
            high += weight;
        }

        while (low < high) {
            long capacity = low + (high - low) / 2;
            int requiredDays = 1;
            long load = 0;

            for (int weight : weights) {
                if (load + weight > capacity) {
                    requiredDays++;
                    load = 0;
                }
                load += weight;
            }

            if (requiredDays <= days) {
                high = capacity;
            } else {
                low = capacity + 1;
            }
        }

        return low;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int days = scanner.nextInt();
        int[] weights = new int[n];
        for (int i = 0; i < n; i++) {
            weights[i] = scanner.nextInt();
        }

        System.out.println(minCapacity(weights, days));
        scanner.close();
    }
}
