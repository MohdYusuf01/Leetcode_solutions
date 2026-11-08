
import java.util.*;

class Solution {

    public int slidingPuzzle(int[][] board) {

        StringBuilder sb = new StringBuilder();

        // Convert 2D board into string
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 3; j++) {
                sb.append(board[i][j]);
            }
        }

        String start = sb.toString();
        String target = "123450";

        // Possible neighbors for each index of 0
        int[][] directions = {
            {1, 3},       // index 0
            {0, 2, 4},    // index 1
            {1, 5},       // index 2
            {0, 4},       // index 3
            {1, 3, 5},    // index 4
            {2, 4}        // index 5
        };

        Queue<String> queue = new LinkedList<>();
        Set<String> visited = new HashSet<>();

        queue.offer(start);
        visited.add(start);

        int moves = 0;

        while (!queue.isEmpty()) {

            int size = queue.size();

            for (int i = 0; i < size; i++) {

                String current = queue.poll();

                if (current.equals(target)) {
                    return moves;
                }

                int zero = current.indexOf('0');

                for (int next : directions[zero]) {

                    char[] arr = current.toCharArray();

                    // Swap 0 with adjacent tile
                    char temp = arr[zero];
                    arr[zero] = arr[next];
                    arr[next] = temp;

                    String newState = new String(arr);

                    if (!visited.contains(newState)) {
                        visited.add(newState);
                        queue.offer(newState);
                    }
                }
            }

            moves++;
        }

        return -1;
    }
}

