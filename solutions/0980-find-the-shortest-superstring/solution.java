
import java.util.*;

class Solution {

    public String shortestSuperstring(String[] words) {

        int n = words.length;
        int[][] overlap = new int[n][n];

        // Step 1: Calculate maximum overlap
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {

                if (i == j) continue;

                int max = Math.min(words[i].length(), words[j].length());

                for (int k = max; k >= 1; k--) {

                    if (words[i].endsWith(words[j].substring(0, k))) {
                        overlap[i][j] = k;
                        break;
                    }
                }
            }
        }

        // Step 2: Initialize DP
        int total = 1 << n;
        int[][] dp = new int[total][n];
        int[][] parent = new int[total][n];

        for (int[] row : dp) {
            Arrays.fill(row, Integer.MAX_VALUE / 2);
        }

        for (int[] row : parent) {
            Arrays.fill(row, -1);
        }

        // Step 3: Bitmask DP
        for (int i = 0; i < n; i++) {
            dp[1 << i][i] = words[i].length();
        }

        for (int mask = 1; mask < total; mask++) {

            for (int i = 0; i < n; i++) {

                if ((mask & (1 << i)) == 0) {
                    continue;
                }

                for (int j = 0; j < n; j++) {

                    if ((mask & (1 << j)) != 0) {
                        continue;
                    }

                    int newMask = mask | (1 << j);

                    int newLength = dp[mask][i]
                            + words[j].length()
                            - overlap[i][j];

                    if (newLength < dp[newMask][j]) {

                        dp[newMask][j] = newLength;
                        parent[newMask][j] = i;
                    }
                }
            }
        }

        // Step 4: Find minimum ending word
        int fullMask = total - 1;
        int last = -1;
        int minLength = Integer.MAX_VALUE;

        for (int i = 0; i < n; i++) {

            if (dp[fullMask][i] < minLength) {
                minLength = dp[fullMask][i];
                last = i;
            }
        }

        // Step 5: Reconstruct the order
        List<Integer> path = new ArrayList<>();

        int mask = fullMask;

        while (last != -1) {

            path.add(last);

            int prev = parent[mask][last];

            mask ^= (1 << last);
            last = prev;
        }

        Collections.reverse(path);

        // Step 6: Build the shortest superstring
        StringBuilder result = new StringBuilder();

        result.append(words[path.get(0)]);

        for (int i = 1; i < path.size(); i++) {

            int prev = path.get(i - 1);
            int curr = path.get(i);

            result.append(
                words[curr].substring(overlap[prev][curr])
            );
        }

        return result.toString();
    }
}

