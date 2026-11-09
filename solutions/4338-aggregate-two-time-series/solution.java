import java.util.*;

class Solution {
    public List<List<Integer>> aggregateTimeSeries(int[][] series1, int[][] series2) {

        TreeSet<Integer> timestamps = new TreeSet<>();

        for (int[] a : series1) {
            timestamps.add(a[0]);
        }

        for (int[] b : series2) {
            timestamps.add(b[0]);
        }

        List<List<Integer>> result = new ArrayList<>();

        int i = 0, j = 0;

        for (int time : timestamps) {

            while (i < series1.length && series1[i][0] < time) {
                i++;
            }

            while (j < series2.length && series2[j][0] < time) {
                j++;
            }

            int val1 = (i < series1.length) ? series1[i][1] : 0;
            int val2 = (j < series2.length) ? series2[j][1] : 0;

            result.add(Arrays.asList(time, val1 + val2));
        }

        return result;
    }
}
