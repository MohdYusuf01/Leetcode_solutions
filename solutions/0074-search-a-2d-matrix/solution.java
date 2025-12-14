class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
    int ans = Search(matrix, target);
    if(ans==1){
        return true;
    }
    else{
    return false;
    }
	}

	public static int Search(int [][] arr, int item) {
		
		int row = 0;
		int col = arr[0].length-1;
		
		while(row<arr.length &&col>=0 ) {
			if(arr[row][col] == item) {
				return 1;
			}
			else if(arr[row][col] > item) {
				col--;
			}
			else {
				row++;
			}
		}
		return 0;
	}
	
}
