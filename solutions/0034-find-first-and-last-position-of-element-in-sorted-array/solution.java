class Solution {
    public int[] searchRange(int[] nums, int target) {
       return Position(nums, target); 
    }

    public static int [] Position(int [] arr, int item) {
		int [] ans = {-1,-1};
		for(int i = 0; i<arr.length; i++) {
			if(arr[i] == item) {
				ans[0] = i;
				break;
			}
//			else {
//				ans[0] = -1;
//			}
		}
		for(int i = arr.length-1; i>=0; i--) {
			if(arr[i] == item) {
				ans[1] = i;
				break;
			}
//			else {
//				ans[1] = -1;
//			}
		}
		return ans;
	}

}
