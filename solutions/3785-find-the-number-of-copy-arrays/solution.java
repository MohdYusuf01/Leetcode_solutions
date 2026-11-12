
class Solution {
    public int countArrays(int[] original, int[][] bounds) {

        long low = Long.MIN_VALUE;
        long high = Long.MAX_VALUE;

        long diff = 0;

        for (int i = 0; i < original.length; i++) {

            low = Math.max(low, bounds[i][0] - diff);
            high = Math.min(high, bounds[i][1] - diff);

            if (i < original.length - 1) {
                diff += (long) original[i + 1] - original[i];
            }
        }

        return (int) Math.max(0, high - low + 1);
    }
}

