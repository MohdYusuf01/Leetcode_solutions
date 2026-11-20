
import java.util.*;

class Solution {

    int m, n;

    int[][] directions = {
        {-1, 0},
        {1, 0},
        {0, -1},
        {0, 1}
    };

    public List<List<Integer>> pacificAtlantic(int[][] heights) {

        m = heights.length;
        n = heights[0].length;

        boolean[][] pacific = new boolean[m][n];
        boolean[][] atlantic = new boolean[m][n];

        // Pacific Ocean: First row and first column
        for (int i = 0; i < m; i++) {
            dfs(heights, i, 0, pacific);
        }

        for (int j = 0; j < n; j++) {
            dfs(heights, 0, j, pacific);
        }

        // Atlantic Ocean: Last row and last column
        for (int i = 0; i < m; i++) {
            dfs(heights, i, n - 1, atlantic);
        }

        for (int j = 0; j < n; j++) {
            dfs(heights, m - 1, j, atlantic);
        }

        List<List<Integer>> result = new ArrayList<>();

        // Find cells that can reach both oceans
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                if (pacific[i][j] && atlantic[i][j]) {

                    result.add(Arrays.asList(i, j));
                }
            }
        }

        return result;
    }

    private void dfs(int[][] heights, int r, int c,
                     boolean[][] visited) {

        visited[r][c] = true;

        for (int[] dir : directions) {

            int nr = r + dir[0];
            int nc = c + dir[1];

            // Check boundaries
            if (nr < 0 || nc < 0 ||
                nr >= m || nc >= n) {
                continue;
            }

            // Already visited
            if (visited[nr][nc]) {
                continue;
            }

            // Reverse flow: Move to higher or equal height
            if (heights[nr][nc] >= heights[r][c]) {

                dfs(heights, nr, nc, visited);
            }
        }
    }
}

