class Solution {
    public List<Integer> selfDividingNumbers(int left, int right) {
        return Number(left,  right);
    }
    public static List<Integer> Number(int left, int right) {
		 ArrayList<Integer> ll = new ArrayList<>();
		
		 int i = left;
		 while(i<=right) {
			 if (IsDivisible(i)) {
				 ll.add(i);
			 }
			 i++;
		 }
		 return ll;
	}
	
	public static boolean IsDivisible(int i) {
		int temp = i;
		
	while(temp>0) {
		int digit = temp%10;
		if(digit==0 || i%digit!=0) {
			return false;
		}
		temp/=10;
	}
	return true;
		
	}
	
}
