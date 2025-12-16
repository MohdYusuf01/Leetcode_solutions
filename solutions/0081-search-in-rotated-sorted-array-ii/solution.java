import java.util.*;
class Solution {
    public boolean search(int[] nums, int target) {
        Arrays.sort(nums);
       int ans = (Binary(nums,target));
       if(ans==-1){
        return false;
       }
       else{
        return true;
       } 
    }
   public static int Binary(int [] arr, int item) {
		int lo = 0;
		int hi = arr.length-1;
		
		while(lo<=hi) {
			int mid = (lo + hi)/2;
			if(arr[mid]==item) {
				return mid;
			}
			else if(arr[mid]<item) {
				lo = mid+1;
			}
			else {
				hi = mid-1;
			}
		}
		return -1;
	}

}

