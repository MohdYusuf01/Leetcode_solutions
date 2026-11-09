
class Solution {
    public int[][] resultGrid(int[][] image, int threshold) {

        int m = image.length;
        int n = image[0].length;

        int[][] sum = new int[m][n];
        int[][] count = new int[m][n];

        // Check every possible 3 x 3 region
        for (int i = 0; i <= m - 3; i++) {
            for (int j = 0; j <= n - 3; j++) {

                boolean valid = true;
                int total = 0;

                // Calculate region sum
                for (int r = i; r < i + 3; r++) {
                    for (int c = j; c < j + 3; c++) {

                        total += image[r][c];

                        // Check horizontal adjacent pixels
                        if (c < j + 2 &&
                            Math.abs(image[r][c] - image[r][c + 1]) > threshold) {
                            valid = false;
                        }

                        // Check vertical adjacent pixels
                        if (r < i + 2 &&
                            Math.abs(image[r][c] - image[r + 1][c]) > threshold) {
                            valid = false;
                        }
                    }
                }

                // If region is valid
                if (valid) {

                    int avg = total / 9;

                    // Add average to all 9 pixels
                    for (int r = i; r < i + 3; r++) {
                        for (int c = j; c < j + 3; c++) {

                            sum[r][c] += avg;
                            count[r][c]++;
                        }
                    }
                }
            }
        }

        // Construct result grid
        int[][] result = new int[m][n];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                if (count[i][j] == 0) {
                    result[i][j] = image[i][j];
                } else {
                    result[i][j] = sum[i][j] / count[i][j];
                }
            }
        }

        return result;
    }
}

