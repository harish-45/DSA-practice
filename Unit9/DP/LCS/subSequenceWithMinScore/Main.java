package Unit9.DP.LCS.subSequenceWithMinScore;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        String s = "abacaba";
        String t = "bzaa";

        System.out.println(minimumScore(s, t));
    }

    public static int minimumScore(String s, String t) {
        int n = s.length();
        int m = t.length();
        int[] left = new int[m];
        int[] right = new int[m];
        Arrays.fill(left, -1);
        Arrays.fill(right, -1);

        int i = 0, j = 0;
        while (i < n && j < m) {
            if (s.charAt(i) == t.charAt(j)) {
                left[j++] = i++;
            } else {
                i++;
            }
        }
        i = n - 1;
        j = m - 1;
        while (i >= 0 && j >= 0) {
            if (s.charAt(i) == t.charAt(j)) {
                right[j--] = i--;
            } else {
                i--;
            }
        }

        int min = m;
        for (int k = 0; k < m; k++) {
            if (left[k] == -1)
                break;
            min = Math.min(min, m - 1 - k);
        }

        for (int k = 0; k < m; k++) {
            if (right[k] != -1) {
                min = Math.min(min, k);
                break;
            }
        }

        if (min == 0)
            return 0;
        i = 0;
        j = 1;

        while (i < m && j < m) {
            if (right[j] == -1) {
                j++;
                continue;
            }
            if (left[i] == -1)
                break;
            if (i >= j) {
                j++;
                continue;
            }
            if (left[i] < right[j]) {
                int score = j - i - 1;
                min = Math.min(min, score);
                i++;
            } else {
                j++;
            }
        }
        return min;
    }
}