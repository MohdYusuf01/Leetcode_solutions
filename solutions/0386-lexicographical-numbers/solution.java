class Solution {
    public List<Integer> lexicalOrder(int n) {
        List<Integer> ll= new ArrayList<>();
        Order(0, n, ll);
        return ll;        
    }
    public static void Order(int current, int n, List<Integer> ll) {
		if(current>n)
			return;
            if(current!=0)
                ll.add(current);
		int i=0;
		if(current==0)
			i=1;
		for(; i<=9;i++)
		{
			
			Order(current*10+i, n, ll);
		}
		
		
	}

}
