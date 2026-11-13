
class Solution {
    public String findTheString(int[][] lcp) {

        int n = lcp.length;
        char[] ans = new char[n];

        int ch = 0;

        // Step 1: Construct lexicographically smallest string
        for (int i = 0; i < n; i++) {

            if (ans[i] == '\0') {

                if (ch == 26) {
                    return "";
                }

                char c = (char) ('a' + ch);

                for (int j = 0; j < n; j++) {
                    if (lcp[i][j] > 0) {
                        ans[j] = c;
                    }
                }

                ch++;
            }
        }

        // Step 2: Validate the LCP matrix
        for (int i = n - 1; i >= 0; i--) {

            for (int j = n - 1; j >= 0; j--) {

                int expected = 0;

                if (ans[i] == ans[j]) {
                    expected = 1;

                    if (i + 1 < n && j + 1 < n) {
                        expected += lcp[i + 1][j + 1];
                    }
                }

                if (lcp[i][j] != expected) {
                    return "";
                }
            }
        }

        return new String(ans);
    }
}

