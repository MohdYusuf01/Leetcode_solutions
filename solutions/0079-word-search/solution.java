class Solution {
    public boolean exist(char[][] board, String word) {
        return search(board, word);

    }

    public static boolean search(char [][] arr, String target) {
		
		for(int i = 0; i<arr.length; i++) {
			for(int j = 0; j<arr[0].length; j++) {
				if(dfs(arr,target,i,j,0)) {
					return true;
				}
			}
		}
		return false;
		
	}
	
	public static boolean dfs(char [][] arr, String target, int i, int j, int idx) {
		
		if(idx==target.length()) {
			return true;
		}
		
		if(i<0 || j<0 || i>=arr.length || j>=arr[0].length) {
			return false;
		}
		
		if(arr[i][j] != target.charAt(idx)) {
			return false;
		}
		
		char temp = arr[i][j];
		arr[i][j] = 'X';
		
		boolean found = dfs(arr,target,i+1,j,idx+1)  || dfs(arr,target,i-1,j,idx+1) || dfs(arr,target,i,j+1,idx+1) || dfs(arr,target,i,j-1,idx+1);
		
arr[i][j] = temp;

		return found;
		
	}
	

}

