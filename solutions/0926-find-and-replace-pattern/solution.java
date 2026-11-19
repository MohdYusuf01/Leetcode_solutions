class Solution {

    public List<String> findAndReplacePattern(String[] words, String pattern) {

        List<String> result = new ArrayList<>();

        for (String word : words) {

            if (isMatch(word, pattern)) {
                result.add(word);
            }
        }

        return result;
    }

    public boolean isMatch(String word, String pat) {

        Map<Character, Character> map1 = new HashMap<>();
        Map<Character, Character> map2 = new HashMap<>();

        for (int i = 0; i < word.length(); i++) {

            char w = word.charAt(i);
            char p = pat.charAt(i);

            if (map1.containsKey(p)) {
                if (map1.get(p) != w) {
                    return false;
                }
            } else {
                map1.put(p, w);
            }

            if (map2.containsKey(w)) {
                if (map2.get(w) != p) {
                    return false;
                }
            } else {
                map2.put(w, p);
            }
        }

        return true;
    }
}

