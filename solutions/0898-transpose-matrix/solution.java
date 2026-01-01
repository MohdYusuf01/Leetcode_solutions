class Solution {
    public int[][] transpose(int[][] matrix) {
        
        return Transpose(matrix);
    }

   public static int [][] Transpose(int [][]arr) {
		
		int m = arr[0].length;
		int n = arr.length;
		
		int [][] res = new int[m][n];
		for(int i = 0; i<arr.length; i++) {
			for(int j = 0; j<arr[i].length; j++) {

				
				res[j][i] = arr[i][j];
				
			}
		}
		return res;
		
	}

}
