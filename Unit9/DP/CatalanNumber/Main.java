package Unit9.DP.CatalanNumber;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        int n = 4;
        count = 0;
        // System.out.println(catalanRec(n));
        System.out.println(count);

        memo = new int[n + 1];
        Arrays.fill(memo, -1);
        count = 0;
        System.out.println(catalanMemo(n));
        System.out.println(count);

        System.out.println(catalanTabu(n));
    }

    public static int catalanTabu(int n) {
        int[] dp = new int[n + 1];
        dp[0] = 1;
        dp[1] = 1;
        for (int i = 2; i <= n; i++) {
            for (int j = 0; j <= i - 1; j++) {
                dp[i] += dp[j] * dp[i - j - 1];
            }
        }
        return dp[n];
    }

    static int[] memo;
    static int count;

    public static int catalanMemo(int n) {
        count++;
        if (n == 0 || n == 1)
            return 1;
        if (memo[n] != -1) {
            return memo[n];
        }

        int ans = 0;
        for (int i = 0; i <= n - 1; i++) {
            ans += catalanMemo(i) * catalanMemo(n - i - 1);
        }

        return memo[n] = ans;
    }

    public static int catalanRec(int n) {
        count++;
        if (n == 0 || n == 1)
            return 1;
        int ans = 0;
        for (int i = 0; i <= n - 1; i++) {
            ans += catalanRec(i) * catalanRec(n - i - 1);
        }
        return ans;
    }
}
