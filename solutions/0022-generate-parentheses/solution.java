class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> ll = new ArrayList<>();
        Parenthesis(n, "", 0, 0, ll);
        // System.out.println(ll);
        return ll;
    }

    public static void Parenthesis(int n, String ans, int open, int close, List<String> ll) {
        if (open == n && close == n) {
            //			System.out.println(ans); 

            ll.add(ans);
            return;
        }
        if (open > n || close > open) {
            return;
        }

        Parenthesis(n, ans + "(", open + 1, close, ll);
        Parenthesis(n, ans + ")", open, close + 1, ll);
    }

}

