
import java.util.*;

class Solution {
    public boolean hasValidPath(char[][] grid) {

        int m = grid.length;
        int n = grid[0].length;

        if ((m + n) % 2 == 0) {
            return false;
        }

        boolean[][][] dp =
            new boolean[m][n][m + n + 1];

        if (grid[0][0] == '(') {
            dp[0][0][1] = true;
        } else {
            return false;
        }

        for (int i = 0; i < m; i++) {

            for (int j = 0; j < n; j++) {

                for (int b = 0; b <= m + n; b++) {

                    if (!dp[i][j][b]) {
                        continue;
                    }

                    // Move down
                    if (i + 1 < m) {
                        int nb = b +
                            (grid[i + 1][j] == '(' ? 1 : -1);

                        if (nb >= 0) {
                            dp[i + 1][j][nb] = true;
                        }
                    }

                    // Move right
                    if (j + 1 < n) {
                        int nb = b +
                            (grid[i][j + 1] == '(' ? 1 : -1);

                        if (nb >= 0) {
                            dp[i][j + 1][nb] = true;
                        }
                    }
                }
            }
        }

        return dp[m - 1][n - 1][0];
    }
}

