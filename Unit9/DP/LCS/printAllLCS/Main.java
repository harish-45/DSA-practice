package Unit9.DP.LCS.printAllLCS;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;

/**
 * Main
 */
public class Main {

    public static void main(String[] args) {
        String s1 = "abaaa";
        String s2 = "baabaca";

        System.out.println(Solution1.allLCS(s1, s2));
    }

    /**
     * Solution1 :: need to optimize
     */
    public class Solution1 {
        public static ArrayList<String> allLCS(String s1, String s2) {
            int m = s1.length();
            int n = s2.length();
            int[][] dp = new int[m + 1][n + 1];
            for (int i = 1; i <= m; i++) {
                for (int j = 1; j <= n; j++) {
                    if (s1.charAt(i - 1) == (s2.charAt(j - 1))) {
                        dp[i][j] = 1 + dp[i - 1][j - 1];
                    } else {
                        dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                    }
                }
            }
            list = new ArrayList<>();
            int lcs = dp[m][n];
            allLCS(s1, s2, dp, m, n, 0, lcs, "");
            Collections.sort(list);
            return list;
        }

        static ArrayList<String> list;
        static HashSet<String> set = new HashSet<>();

        public static void allLCS(String s1, String s2, int[][] dp, int i, int j, int k,
                int lcs, String lcsStr) {
            if (lcsStr.length() == lcs) {
                if (set.add(lcsStr)) {
                    list.add(lcsStr);
                }
                return;
            }

            if (s1.charAt(i - 1) == (s2.charAt(j - 1))) {
                allLCS(s1, s2, dp, i - 1, j - 1, k, lcs, s1.charAt(i - 1) + lcsStr);
            } else if (dp[i - 1][j] == dp[i][j - 1]) {
                allLCS(s1, s2, dp, i - 1, j, k, lcs, lcsStr);
                allLCS(s1, s2, dp, i, j - 1, k + 1, lcs, lcsStr);

            } else if (dp[i - 1][j] > dp[i][j - 1]) {
                allLCS(s1, s2, dp, i - 1, j, k, lcs, lcsStr);

            } else {
                allLCS(s1, s2, dp, i, j - 1, k, lcs, lcsStr);
            }
        }
    }
}