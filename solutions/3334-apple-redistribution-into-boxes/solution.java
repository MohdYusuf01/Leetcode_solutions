class Solution {
    public int minimumBoxes(int[] apple, int[] capacity) {
        return Boxes(apple, capacity);
    }

    public static int Boxes(int [] arr, int [] cap) {
		int sum = Sum(arr);
		int boxes = 0;
		int bsum = 0;
		Arrays.sort(cap);
		for(int i = cap.length-1; i>=0; i--) {
			bsum += cap[i];
			if(bsum>=sum) {
				boxes+=1;
				return boxes;
				
			}
			else if(bsum<sum) {
				boxes +=1;
			}
			else {
				return boxes;
			}
		}
		return boxes;
		
	}

	public static int Sum(int [] arr) {
		int sum = 0;
		for(int i = 0; i<arr.length; i++) {
			sum += arr[i];
		}
		return sum;
	}
	
}

