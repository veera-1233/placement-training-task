import java.util.Scanner;

class SearchRange {
    private static int lowerBound(int[] arr, int key) {
        int left = 0;
        int right = arr.length;
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (arr[mid] < key) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        return left;
    }

    private static int upperBound(int[] arr, int key) {
        int left = 0;
        int right = arr.length;
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (arr[mid] <= key) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        return left;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int key = sc.nextInt();

        int first = lowerBound(arr, key);
        if (first == n || arr[first] != key) {
            System.out.println("-1 -1 0");
        } else {
            int endExclusive = upperBound(arr, key);
            int last = endExclusive - 1;
            System.out.println(first + " " + last + " " + (endExclusive - first));
        }
        sc.close();
    }
}
