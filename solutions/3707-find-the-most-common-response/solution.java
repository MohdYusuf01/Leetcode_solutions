class Solution {
    public String findCommonResponse(List<List<String>> responses) {

        HashMap<String, Integer> map = new HashMap<>();

        for (List<String> day : responses) {

            HashSet<String> set = new HashSet<>(day);

            for (String word : set) {
                map.put(word, map.getOrDefault(word, 0) + 1);
            }
        }

        String ans = "";
        int maxCount = 0;

        for (String word : map.keySet()) {

            int count = map.get(word);

            if (count > maxCount ||
                (count == maxCount && word.compareTo(ans) < 0)) {

                maxCount = count;
                ans = word;
            }
        }

        return ans;
    }
}

