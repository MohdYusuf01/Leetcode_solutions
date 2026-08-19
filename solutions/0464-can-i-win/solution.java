class Solution {

    private int max;
    private int desired;
    private Boolean[] memo;

    public boolean canIWin(int maxChoosableInteger, int desiredTotal) {

        if (desiredTotal <= 0) {
            return true;
        }

        int totalSum = maxChoosableInteger * (maxChoosableInteger + 1) / 2;

        if (totalSum < desiredTotal) {
            return false;
        }

        this.max = maxChoosableInteger;
        this.desired = desiredTotal;

        this.memo = new Boolean[1 << max];

        return dfs(0, desiredTotal);
    }

    private boolean dfs(int mask, int remaining) {

        if (memo[mask] != null) {
            return memo[mask];
        }

        for (int i = 1; i <= max; i++) {

            int bit = 1 << (i - 1);

            if ((mask & bit) != 0) {
                continue;
            }

            if (i >= remaining) {
                return memo[mask] = true;
            }

            int newMask = mask | bit;

            if (!dfs(newMask, remaining - i)) {
                return memo[mask] = true;
            }
        }

        return memo[mask] = false;
    }
}
