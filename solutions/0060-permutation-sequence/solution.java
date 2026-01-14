class Solution {
    public String getPermutation(int n, int k) {
        String str = "";
        for(int i = 1; i<=n; i++){
    str = str+i;
        }
        return Print(str,"",k);
    }

     int count = 0;
			 public String Print(String ques, String ans, int k) {

        if (ques.length() == 0) {
            count++;
            if (count == k) {
                return ans;
            }
            return "";
        }

        for (int i = 0; i < ques.length(); i++) {
            char ch = ques.charAt(i);
            String s1 = ques.substring(0, i);
            String s2 = ques.substring(i + 1);

            String res = Print(s1 + s2, ans + ch, k);
            if (!res.isEmpty()) {
                return res;
            }
        }
        return "";
    }
}

