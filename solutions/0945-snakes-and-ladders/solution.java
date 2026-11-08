
import java.util.*;

class Solution {
    public int snakesAndLadders(int[][] board) {

        int n = board.length;
        int target = n * n;

        Queue<int[]> queue = new LinkedList<>();
        boolean[] visited = new boolean[target + 1];

        queue.offer(new int[]{1, 0});
        visited[1] = true;

        while (!queue.isEmpty()) {

            int[] current = queue.poll();

            int square = current[0];
            int moves = current[1];

            if (square == target) {
                return moves;
            }

            for (int dice = 1; dice <= 6; dice++) {

                int next = square + dice;

                if (next > target) {
                    break;
                }

                int rowFromBottom = (next - 1) / n;
                int col = (next - 1) % n;

                int row = n - 1 - rowFromBottom;

                if (rowFromBottom % 2 == 1) {
                    col = n - 1 - col;
                }

                if (board[row][col] != -1) {
                    next = board[row][col];
                }

                if (!visited[next]) {

                    visited[next] = true;

                    queue.offer(new int[]{
                        next,
                        moves + 1
                    });
                }
            }
        }

        return -1;
    }
}

