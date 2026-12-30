import java.util.Scanner;

public class Day6 {
    private static long trapBruteForce(int[] heights) {
        long water = 0;
        for (int i = 1; i < heights.length - 1; i++) {
            int leftMax = 0;
            int rightMax = 0;
            for (int j = 0; j < i; j++) {
                leftMax = Math.max(leftMax, heights[j]);
            }
            for (int j = i + 1; j < heights.length; j++) {
                rightMax = Math.max(rightMax, heights[j]);
            }
            water += Math.max(0, Math.min(leftMax, rightMax) - heights[i]);
        }
        return water;
    }

    private static long trapDynamicProgramming(int[] heights) {
        if (heights.length == 0) {
            return 0;
        }

        int[] leftMax = new int[heights.length];
        int[] rightMax = new int[heights.length];
        leftMax[0] = heights[0];
        for (int i = 1; i < heights.length; i++) {
            leftMax[i] = Math.max(leftMax[i - 1], heights[i]);
        }

        rightMax[heights.length - 1] = heights[heights.length - 1];
        for (int i = heights.length - 2; i >= 0; i--) {
            rightMax[i] = Math.max(rightMax[i + 1], heights[i]);
        }

        long water = 0;
        for (int i = 0; i < heights.length; i++) {
            water += Math.max(0, Math.min(leftMax[i], rightMax[i]) - heights[i]);
        }
        return water;
    }

    private static long trapTwoPointers(int[] heights) {
        int left = 0;
        int right = heights.length - 1;
        int leftMax = 0;
        int rightMax = 0;
        long water = 0;

        while (left < right) {
            if (heights[left] < heights[right]) {
                leftMax = Math.max(leftMax, heights[left]);
                water += leftMax - heights[left];
                left++;
            } else {
                rightMax = Math.max(rightMax, heights[right]);
                water += rightMax - heights[right];
                right--;
            }
        }
        return water;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int[] heights = new int[n];
        for (int i = 0; i < n; i++) {
            heights[i] = scanner.nextInt();
        }
        System.out.println(trapTwoPointers(heights));
        scanner.close();
    }
}
