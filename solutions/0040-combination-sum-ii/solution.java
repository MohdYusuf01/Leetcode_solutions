class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        combination(candidates, target, result);
        return result;
    }

    public static List<List<Integer>> combination(int[] arr, int target, List<List<Integer>> result) {

        Arrays.sort(arr);
        sum(arr, target, 0, new ArrayList<>(), result);
        return result;

    }

    public static void sum(int[] arr, int target, int start, List<Integer> path, List<List<Integer>> result) {

        if (target == 0) {
            result.add(new ArrayList<>(path));
            return;
        }

        for (int i = start; i < arr.length; i++) {

            if (i > start && arr[i] == arr[i - 1]) {
                continue;
            }

            if (arr[i] > target) {
                break;
            }

            path.add(arr[i]);
            sum(arr, target - arr[i], i + 1, path, result);
            path.remove(path.size() - 1);

        }

    }

}
