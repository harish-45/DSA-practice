package Unit9.DP.DP2D.NinjaTraining;

public class Main {
    public static void main(String[] args) {
        int[][] points = {
                { 1, 2, 5 },
                { 3, 1, 1 },
                { 3, 3, 3 }
        };

        System.out.println(solve(points, points.length, -1));

        System.out.println(tabulation(points));

        System.out.println(maximumPoints(points));
    }

    public static int solve(int[][] points, int n, int last) {
        if (n == 0)
            return 0;

        int ans = 0;
        for (int i = 0; i < points[n - 1].length; i++) {
            if (i == last)
                continue;

            ans = Math.max(ans, points[n - 1][i] + solve(points, n - 1, i));
        }
        return ans;
    }

    public static int tabulation(int[][] points) {
        int n = points.length;
        int[][] dp = new int[n][3];

        for (int i = 0; i < 3; i++) {
            dp[0][i] = points[0][i];
        }

        for (int i = 1; i < n; i++) {
            for (int curr = 0; curr < points[i].length; curr++) {
                for (int last = 0; last < points[curr].length; last++) {
                    if (last == curr) {
                        continue;
                    }
                    dp[i][curr] = Math.max(dp[i][curr], points[i][curr] + dp[i - 1][last]);
                }
            }
        }
        int max = 0;
        for (int point : dp[n - 1])
            if (max < point)
                max = point;
        return max;
    }

    // O (1) Space Complexity
    public static int maximumPoints(int points[][]) {
        int n = points.length;
        for (int i = 1; i < n; i++) {
            for (int j = 0; j < 3; j++) {
                if (j == 0) {
                    points[i][j] += Math.max(points[i - 1][1], points[i - 1][2]);
                } else if (j == 1) {
                    points[i][j] += Math.max(points[i - 1][0], points[i - 1][2]);
                } else {
                    points[i][j] += Math.max(points[i - 1][0], points[i - 1][1]);
                }
            }
        }

        int max = 0;
        for (int point : points[n - 1])
            if (max < point)
                max = point;
        return max;
    }
}
