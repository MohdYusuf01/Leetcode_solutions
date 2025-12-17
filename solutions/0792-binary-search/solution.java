class Solution {
    public int search(int[] nums, int target) {
        return Binary(nums,target);
    }
    public static int Binary(int [] arr, int item) {
		int lo = 0;
		int hi = arr.length-1;
		while(lo<=hi) {
			int mid = (lo+hi)/2;
			if(arr[mid]==item) {
				return mid;
			}
		else if(arr[mid]<item){
				lo = mid+1;
			}
			else {
				hi = mid-1;
			}
		}
		return -1;
	}

}

