package Unit9.DP.MinMAX.MinCostToTickits;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        int[] days = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 30, 31 };
        int[] costs = { 2, 7, 15 };

        System.out.println(solve(days, costs, days.length - 1));

        memo = new int[days.length];
        Arrays.fill(memo, -1);
        System.out.println(memoization(days, costs, days.length - 1));

        System.out.println("tabulation :  " + tabulation(days, costs));
    }

    public static int tabulation(int[] days, int[] costs) {
        int n = days.length;
        int[] dp = new int[n];
        for (int i = 0; i < n; i++) {
            int min = Integer.MAX_VALUE;
            for (int j = 0; j < 3; j++) {
                int cost = costs[j];
                int day = days[i];
                int idx = i;
                if (j == 0) {
                    idx = idx - 1;
                } else {
                    if (j == 1) {
                        day -= 7;
                    } else if (j == 2) {
                        day -= 30;
                    }
                    while (idx >= 0 && days[idx] > day)
                        --idx;
                }

                if (idx >= 0) {
                    cost += dp[idx];
                }

                min = Math.min(min, cost);
            }
            dp[i] = min;

        }
        return dp[n - 1];
    }

    static int[] memo;

    public static int memoization(int[] days, int[] costs, int i) {
        if (i >= days.length) {
            return 0;
        }

        if (memo[i] != -1) {
            return memo[i];
        }

        int next1 = costs[0];
        if (i > 0) {
            next1 += memoization(days, costs, i - 1);
        }

        // next 7 days
        int next7 = costs[1];
        int idx = i;
        int day = days[i] - 7;
        while (idx >= 0 && days[idx] > day) {
            idx--;
        }
        if (idx >= 0) {
            next7 += memoization(days, costs, idx);
        }

        // next 30 days
        int next30 = costs[2];
        idx = i;
        day = days[i] - 30;
        while (idx >= 0 && days[idx] > day) {
            idx--;
        }
        if (idx >= 0) {
            next30 += memoization(days, costs, idx);
        }

        return memo[i] = Math.min(next1, Math.min(next7, next30));
    }

    public static int solve(int[] days, int[] costs, int i) {
        if (i >= days.length) {
            return 0;
        }

        int next1 = costs[0];
        if (i > 0) {
            next1 += solve(days, costs, i - 1);
        }

        // next 7 days
        int next7 = costs[1];
        int idx = i;
        int day = days[i] - 7;
        while (idx >= 0 && days[idx] > day) {
            idx--;
        }
        if (idx >= 0) {
            next7 += solve(days, costs, idx);
        }

        // next 30 days
        int next30 = costs[2];
        idx = i;
        day = days[i] - 30;
        while (idx >= 0 && days[idx] > day) {
            idx--;
        }
        if (idx >= 0) {
            next30 += solve(days, costs, idx);
        }

        return Math.min(next1, Math.min(next7, next30));
    }

}
