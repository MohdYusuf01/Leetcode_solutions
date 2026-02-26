class Solution {
    public void setZeroes(int[][] matrix) {
        setZero(matrix);

    }

    public static void setZero(int[][] arr) {

		int n = arr.length;
		boolean[] rows = new boolean[arr.length];
		boolean[] cols = new boolean[arr[0].length];

		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr[i].length; j++) {

				if (arr[i][j] == 0) {
					rows[i] = true;
					cols[j] = true;
				}

			}
		}

		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr[i].length; j++) {
				if (rows[i] || cols[j]) {
					arr[i][j] = 0;
				}
			}
		}

	}

}

