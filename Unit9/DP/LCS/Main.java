package Unit9.DP.LCS;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        String str1 = "abcde";
        String str2 = "ace";
        int n = str1.length();
        int m = str2.length();

        System.out.println(Recursion(str1, str1.length(), str2, str2.length()));

        memo = new int[n + 1][m + 1];
        for (int meme[] : memo) {
            Arrays.fill(meme, -1);
        }
        System.out.println(memoization(str1, n, str2, m));

        System.out.println(tabulation(str1, str2));
    }

    public static int Recursion(String str1, int n, String str2, int m) {
        if (n == 0 || m == 0)
            return 0;

        if (str1.charAt(n - 1) == str2.charAt(m - 1)) {
            return Recursion(str1, n - 1, str2, m - 1) + 1;
        } else {
            int ans1 = Recursion(str1, n - 1, str2, m);

            int ans2 = Recursion(str1, n, str2, m - 1);

            return Math.max(ans1, ans2);
        }
    }

    static int[][] memo;

    public static int memoization(String str1, int n, String str2, int m) {
        if (n == 0 || m == 0)
            return 0;

        if (memo[n][m] != -1) {
            return memo[n][m];
        }

        if (str1.charAt(n - 1) == str2.charAt(m - 1)) {
            memo[n][m] = Recursion(str1, n - 1, str2, m - 1) + 1;
        } else {
            int ans1 = Recursion(str1, n - 1, str2, m);

            int ans2 = Recursion(str1, n, str2, m - 1);

            memo[n][m] = Math.max(ans1, ans2);
        }

        return memo[n][m];
    }

    public static int tabulation(String str1, String str2) {
        int n = str1.length();
        int m = str2.length();
        int[][] dp = new int[n + 1][m + 1];

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                if (str1.charAt(i - 1) == str2.charAt(j - 1)) {
                    dp[i][j] = 1 + dp[i - 1][j - 1];
                } else {
                    int ans1 = dp[i - 1][j];

                    int ans2 = dp[i][j - 1];

                    dp[i][j] = Math.max(ans1, ans2);
                }
            }
        }
        return dp[n][m];
    }
}
