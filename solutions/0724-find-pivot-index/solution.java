class Solution {
    public int pivotIndex(int[] nums) {

        return Pivot(nums);
    }
        public static int Pivot(int [] arr) {
				int sum = 0;
				for(int i = 0; i<arr.length; i++) {
					sum+=arr[i];
				}
				int left = 0;
				for(int i = 0; i<arr.length; i++) {
					int right = sum - left-arr[i];
					if(left==right) {
						return i;
					}
					left+=arr[i];
				}
				return -1;
	}
    }

