class Solution {
    public void sortColors(int[] nums) {
        Sort(nums);
    }
        public static void Sort(int [] arr) {
		int lo =0;
		int hi = arr.length-1;
		int i = 0;
		while(i<=hi) {
			if(arr[i]==0) {
				int temp = arr[i];
				arr[i] = arr[lo];
				arr[lo] = temp;
				lo++;
				i++;
			}
			else if(arr[i]==2) {
				int temp =arr[i];
				arr[i] = arr[hi];
				arr[hi] = temp;
				hi--;
			}
			else {
				i++;
			}
		}
	}
	
}

