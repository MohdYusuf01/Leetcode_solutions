class Solution {
    public int[] searchRange(int[] nums, int target) {
       return Position(nums, target); 
    }

    public static int [] Position(int [] arr, int item) {
		int [] ans = {-1,-1};
		int lo = 0, hi = arr.length-1;
		while(lo<=hi) {
			int mid = (lo+hi)/2;
			if(arr[mid] == item) {
				ans[0] = mid;
				hi = mid-1;
			}
			else if(arr[mid]<item) {
				lo = mid+1;
			}
			else {
				hi = mid-1;
			}
		}
		
		lo = 0;
		hi = arr.length-1;
		
		while(lo<=hi) {
			int mid = (lo+hi)/2;
			if(arr[mid] == item) {
				ans[1] = mid;
				lo = mid+1;
			}
			else if(arr[mid]<item) {
				lo = mid+1;
			}
			else {
				hi = mid-1;
			}
		}
		
		return ans;
	}

}
