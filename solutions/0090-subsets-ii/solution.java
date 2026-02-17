class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {

        Arrays.sort(nums);
        List<List<Integer>> res = new ArrayList<>();
        return subset(nums, 0, new ArrayList<>(), res);
    }

    public static List<List<Integer>> subset(int[] arr, int start, List<Integer> temp, List<List<Integer>> res) {

        res.add(new ArrayList<>(temp));

        for (int i = start; i < arr.length; i++) {

            if (i > start && arr[i] == arr[i - 1]) {
                continue;
            }

            temp.add(arr[i]);
            subset(arr, i + 1, temp, res);
            temp.remove(temp.size() - 1);

        }

        return res;

    }

}

