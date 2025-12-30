class Solution {
    public int[][] construct2DArray(int[] original, int m, int n) {
      return New_array(original, m, n);  
    }

   public static int [][] New_array(int [] arr, int m, int n){
		if(arr.length != m*n) {
			return new int[0][0];
		}
		int [] [] arr2 = new int[m][n];
		int idx = 0;
		for(int i = 0; i<m; i++) {
			for(int j = 0; j<n; j++) {
				arr2[i][j] = arr[idx++];
			}
		}
		return arr2;
	}
	
}
