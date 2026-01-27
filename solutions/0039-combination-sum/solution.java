class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
      	
		List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(candidates);
		combination(candidates, target, 0, new ArrayList<>(), result);
		return result;
		
	}

	public static void combination(int [] arr, int target, int start, List<Integer> path, List<List<Integer>> result) {
		
		if(target == 0) {
			result.add(new ArrayList<>(path));
			return;
		}
		
        
		for(int i = start; i<arr.length; i++) {
        if(arr[i]>target){
            break; 
        }
	
			path.add(arr[i]);
			combination(arr, target- arr[i], i, path, result);
			path.remove(path.size()-1);
			
		}
		
	}
	
}
