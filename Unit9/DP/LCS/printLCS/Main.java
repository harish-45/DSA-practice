package Unit9.DP.LCS.printLCS;

/**
 * Main
 */
public class Main {
    public static void main(String[] args) {
        String s1 = "abcde";
        String s2 = "ace";

        printLcs(s1, s2);
    }

    public static void printLcs(String str1, String str2) {
        int m = str1.length();
        int n = str2.length();

        int[][] dp = new int[m + 1][n + 1];
        // dp[i][j] = dp[i][j] states for the maximum lcs by concidering 0- ith chars
        // from str1 && 0 - jth chars from str2;

        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                // as we can see the dp only require the two row the previous state & the curr
                // state to make chnges;
                if (str1.charAt(i - 1) == str2.charAt(j - 1)) {
                    dp[i][j] = 1 + dp[i - 1][j - 1];
                } else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }

        }

        int i = m;
        int j = n;

        String ans = "";
        while (i > 0 && j > 0) {
            if (str1.charAt(i - 1) == str2.charAt(j - 1)) {
                ans = str1.charAt(i - 1) + ans;
                i--;
                j--;
            } else {
                if (dp[i - 1][j] > dp[i][j - 1]) {
                    i--;
                } else {
                    j--;
                }
            }
        }

        System.out.println(ans);
    }
}