class Solution {
    public int arrayPairSum(int[] nums) {
      return Partition(nums);  
    }
    public static int Partition(int [] arr) {
		Arrays.sort(arr);
		int sum = 0;
		for(int i = 0; i<arr.length-1; i+=2) {
				sum += arr[i];
		}
		return sum;
	}
	
}
