class Solution {
    public int flipgame(int[] fronts, int[] backs) {
        Set<Integer> same = new HashSet<>();

        for (int i = 0; i < fronts.length; i++) {
            if (fronts[i] == backs[i]) {
                same.add(fronts[i]);
            }
        }

        int ans = Integer.MAX_VALUE;

        for (int i = 0; i < fronts.length; i++) {
            if (!same.contains(fronts[i])) {
                ans = Math.min(ans, fronts[i]);
            }

            if (!same.contains(backs[i])) {
                ans = Math.min(ans, backs[i]);
            }
        }

        return ans == Integer.MAX_VALUE ? 0 : ans;
    }
}
