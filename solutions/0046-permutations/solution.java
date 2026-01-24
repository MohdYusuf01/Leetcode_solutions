class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
		boolean [] used = new boolean[nums.length];
		permutations(nums, used, new ArrayList<>(), result);
		return result;
		
	}

	public static void permutations(int [] arr, boolean [] used, List<Integer> path, List<List<Integer>> result){
		
		
		if(path.size() == arr.length) {
			result.add(new ArrayList<>(path));
			return;
		}
		
		for(int i = 0; i<arr.length; i++) {
			if(used[i]) continue;
			
			used[i] = true;
			path.add(arr[i]);
			
			permutations(arr, used, path, result);
			
			path.remove(path.size()-1);
			used[i] = false;
			
			
		}
		
	}
	
	
}
