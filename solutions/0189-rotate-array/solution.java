class Solution {
    public void rotate(int[] nums, int k) {
        Rotate(nums,k);
    }
     public static void Rotate(int [] nums, int k) {
		int n  = nums.length;
		k = k%n;
//		reverse of n-k elements(starting)
		Reverse(nums,0,n-k-1);
//		reverse of k elements(last)
		Reverse(nums,n-k,n-1);
//		reverse of elements (full array)
		Reverse(nums,0,n-1);
	}
		public static void Reverse(int [] arr, int i, int j) {
			
			while(i<j) {
				int temp = arr[i];
				arr[i]=arr[j];
				arr[j]=temp;
				i++;
				j--;
			}
		}

}

