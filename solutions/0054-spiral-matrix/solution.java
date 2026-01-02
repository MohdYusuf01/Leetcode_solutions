class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        return Spiral(matrix);
    }

    public static List<Integer> Spiral(int[][] arr){
		int minr = 0, maxr = arr.length-1, minc = 0, maxc = arr[0].length-1, count = 0, t = arr.length*arr[0].length;
		
		List<Integer> list = new ArrayList<>();
		
		while(count<t) {
//			top row
			for(int i = minc; i<=maxc && count<t; i++) {
				list.add(arr[minr][i]);
				count++;
			}
			minr++;
			
//			right column
			for(int i = minr; i<=maxr && count<t; i++) {
				list.add(arr[i][maxc]);
				count++;
			}
			maxc--;
			
//			bottom row
			for(int i = maxc; i>=minc && count<t; i--) {
				list.add(arr[maxr][i]);
				count++;
			}
			maxr--;
			
//			left column
			for(int i = maxr; i>=minr && count<t; i--) {
				list.add(arr[i][minc]);
				count++;
			}
			minc++;
		}
		
		return list;
	}
	
}
