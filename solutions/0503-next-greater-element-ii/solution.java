class Solution {
    public int[] nextGreaterElements(int[] nums) {
        // next(nums);
        // int [] ans = new int[nums.length];
        // for(int i = 0; i<ans.length; i++){
        //     ans[i] = nums[i];
        // }

        return next(nums);
    }
    public static int[] next(int[] arr) {
		int n = arr.length;
		int[] ans = new int[n];
		Arrays.fill(ans, -1);

		Stack<Integer> st = new Stack<>();


		for (int i = 0; i < 2 * n; i++) {
			int idx = i % n;

			while (!st.isEmpty() && arr[idx] > arr[st.peek()]) {
				ans[st.pop()] = arr[idx];
			}

			if (i < n) {
				st.push(idx);
			}
		}

	return ans;
	}
}
