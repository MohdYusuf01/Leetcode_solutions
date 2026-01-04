class Solution {
    public int[][] generateMatrix(int n) {
        return Matrix(n);
    }
    public static int[][] Matrix(int n){
	 int [][] arr = new int[n][n];
	 int minc = 0, maxc = n-1, minr = 0, maxr = n-1;
	 
	 int a = 1;
	 while(a<=n*n) {
		 
//		 top row
		 for(int i = minc; i<=maxc; i++) {
			 arr[minr][i] = a;
			 a++;
		 }
		 minr++;
		 
//		 right column
		 for(int i = minr; i<=maxr; i++) {
			 arr[i][maxc] = a;
			 a++;
		 }
		 maxc--;
		 
//		 bottom row
		 for(int i = maxc; i>=minc; i--) {
			 arr[maxr][i] = a;
			 a++;
		 }
		 maxr--;
		 
//		 left column
		 for(int i = maxr; i>=minr; i--) {
			 arr[i][minc]=a;
			 a++;
		 }
		 minc++;
	 }
	 return arr;
	}

}

