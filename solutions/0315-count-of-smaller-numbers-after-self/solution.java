import java.util.*;

class Solution {

    private int[] nums;
    private int[] indexes;
    private int[] tempIndexes;
    private int[] counts;

    public List<Integer> countSmaller(int[] nums) {
        this.nums = nums;

        int n = nums.length;

        indexes = new int[n];
        tempIndexes = new int[n];
        counts = new int[n];

        for (int i = 0; i < n; i++) {
            indexes[i] = i;
        }

        mergeSort(0, n - 1);

        List<Integer> result = new ArrayList<>();

        for (int count : counts) {
            result.add(count);
        }

        return result;
    }

    private void mergeSort(int left, int right) {
        if (left >= right) {
            return;
        }

        int mid = left + (right - left) / 2;

        mergeSort(left, mid);
        mergeSort(mid + 1, right);

        merge(left, mid, right);
    }

    private void merge(int left, int mid, int right) {

        int i = left;
        int j = mid + 1;
        int k = left;

        int rightSmaller = 0;

        while (i <= mid && j <= right) {

            if (nums[indexes[j]] < nums[indexes[i]]) {
                tempIndexes[k++] = indexes[j++];
                rightSmaller++;
            } else {
                counts[indexes[i]] += rightSmaller;
                tempIndexes[k++] = indexes[i++];
            }
        }

        while (i <= mid) {
            counts[indexes[i]] += rightSmaller;
            tempIndexes[k++] = indexes[i++];
        }

        while (j <= right) {
            tempIndexes[k++] = indexes[j++];
        }

        for (int x = left; x <= right; x++) {
            indexes[x] = tempIndexes[x];
        }
    }
}
