class Solution {
    public List<List<Integer>> generate(int numRows) {
     return pascal(numRows);   
    }

    public static List<List<Integer>> pascal(int n) {
				
			List<List<Integer>> ll = new ArrayList<>();
		int r = 0;
		while(r<n) {
			 List<Integer> row = new ArrayList<>();
			
			int c = 0;
			int i = 1;
		
			while(c<=r) {
				row.add(i);
				i = i * (r-c)/(c+1);
				c++;
			}
			ll.add(row);
			r++;
		}
		return ll;
	}

}

