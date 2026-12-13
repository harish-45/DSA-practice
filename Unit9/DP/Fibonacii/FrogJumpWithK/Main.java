package Unit9.DP.Fibonacii.FrogJumpWithK;

public class Main {
    public static void main(String[] args) {
        int[] height = { 10, 5, 20, 0, 15 };
        int k = 2;

        System.out.println(minJumps(height, k));
    }

    public static int minJumps(int[] height, int k) {
        int n = height.length;
        int dp[] = new int[n];

        for (int i = 1; i < n; i++) {
            int res = Integer.MAX_VALUE;
            for (int j = 1; j <= k; j++) {
                if (i - j < 0)
                    break;

                res = Math.min(res, dp[i - j] + Math.abs(height[i] - height[i - j]));
            }
            dp[i] = res;
        }

        return dp[n - 1];
    }
}
