class Solution {
    static String[] key = { "", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz" };

    public List<String> letterCombinations(String digits) {
        List<String> ll = new ArrayList<>();
        keypad(digits, "", ll);
       return ll;
    }

    public static void keypad(String ques, String ans, List<String> ll) {
        if (ques.length() == 0) {
            //			System.out.println(ans);
            ll.add(ans);
            return;
        }
        char ch = ques.charAt(0);
        String get = key[ch - '0'];
        for (int i = 0; i < get.length(); i++) {
            keypad(ques.substring(1), ans + get.charAt(i), ll);
        }
    }

}
