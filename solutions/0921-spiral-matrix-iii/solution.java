
class Solution {

    public int[][] spiralMatrixIII(int rows, int cols,
                                   int rStart, int cStart) {

        return generateSpiral(rows, cols, rStart, cStart);
    }

    public int[][] generateSpiral(int totalRows, int totalCols,
                                  int startRow, int startCol) {

        int[][] result = new int[totalRows * totalCols][2];

        int[][] directions = {
            {0, 1},   
            {1, 0},  
            {0, -1},  
            {-1, 0}   
        };

        int r = startRow;
        int c = startCol;

        int count = 0;
        int step = 1;
        int dir = 0;

        while (count < totalRows * totalCols) {

            for (int repeat = 0; repeat < 2; repeat++) {

                for (int i = 0; i < step; i++) {

                    if (r >= 0 && r < totalRows &&
                        c >= 0 && c < totalCols) {

                        result[count][0] = r;
                        result[count][1] = c;
                        count++;
                    }

                    r += directions[dir][0];
                    c += directions[dir][1];
                }

                dir = (dir + 1) % 4;
            }

            step++;
        }

        return result;
    }
}

