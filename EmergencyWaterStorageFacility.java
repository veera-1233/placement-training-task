import java.util.*;

public class EmergencyWaterStorageFacility {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int left = 0;
        int right = n - 1;
        long max = 0;

        while (left < right) {
            long area = (long) Math.min(arr[left], arr[right]) * (right - left);

            max = Math.max(max, area);

            if (arr[left] < arr[right]) {
                left++;
            } else {
                right--;
            }
        }

        System.out.println(max);
    }
}
