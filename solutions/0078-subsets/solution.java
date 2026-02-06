class Solution {
    public List<List<Integer>> subsets(int[] nums) {
       return subset(nums);
    }
    
    public static List<List<Integer>> subset(int [] arr){
		
		List<List<Integer>> result = new ArrayList<>();
		
		backtrack(0,arr,new ArrayList<>(),result);
		
		
		return result;
	}
	
	public static void backtrack(int index, int [] arr, List<Integer> current, List<List<Integer>> result) {
		
		result.add(new ArrayList<>(current));
		
		for(int i = index; i<arr.length; i++) {
			current.add(arr[i]);
		
			backtrack(i+1, arr, current, result);
			
			current.remove(current.size()-1);
			
		}
		
    }
}
