class Solution {
    public int searchInsert(int[] nums, int target) {
        return Search(nums,target);
    }
    public static int Search(int [] arr, int item) {

		for(int i = 0; i<arr.length; i++) {
			if(arr[i]>=item) {
				return i;
			}
		}
		return arr.length;
	}

}

