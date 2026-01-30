class Solution {
    public int totalNQueens(int n) {
         boolean[][] board = new boolean[n][n];
		        List<List<String>> ans = solve(board, 0, n);

		        return ans.size();
		    }

		    public static List<List<String>> solve(boolean[][] board, int row, int tq) {

		        List<List<String>> result = new ArrayList<>();

		        if (tq == 0) {
		            result.add(construct(board));
		            return result;
		        }

		        if (row == board.length) {
		            return result;
		        }

		        for (int col = 0; col < board.length; col++) {
		            if (isitsafe(board, row, col)) {
		                board[row][col] = true;

		                result.addAll(solve(board, row + 1, tq - 1));

		                board[row][col] = false;
		            }
		        }

		        return result;
		    }

		    private static List<String> construct(boolean[][] board) {
		        List<String> list = new ArrayList<>();

		        for (int i = 0; i < board.length; i++) {
		            StringBuilder sb = new StringBuilder();
		            for (int j = 0; j < board.length; j++) {
		                sb.append(board[i][j] ? 'Q' : '.');
		            }
		            list.add(sb.toString());
		        }
		        return list;
		    }

		    public static boolean isitsafe(boolean[][] board, int row, int col) {

		        for (int r = row; r >= 0; r--) {
		            if (board[r][col]) return false;
		        }

		        for (int r = row, c = col; r >= 0 && c >= 0; r--, c--) {
		            if (board[r][c]) return false;
		        }

		        for (int r = row, c = col; r >= 0 && c < board.length; r--, c++) {
		            if (board[r][c]) return false;
		        }

		        return true;
		    }
		}

