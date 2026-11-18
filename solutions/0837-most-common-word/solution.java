class Solution {
    public String mostCommonWord(String paragraph, String[] banned) {

        Set<String> bannedSet = new HashSet<>();

        for (String word : banned) {
            bannedSet.add(word);
        }

        paragraph = paragraph.toLowerCase();

        String[] words = paragraph.split("[!?',;. ]+");

        Map<String, Integer> map = new HashMap<>();

        for (String word : words) {
            if (!bannedSet.contains(word)) {
                map.put(word, map.getOrDefault(word, 0) + 1);
            }
        }

        String answer = "";
        int maxCount = 0;

        for (String word : map.keySet()) {
            if (map.get(word) > maxCount) {
                maxCount = map.get(word);
                answer = word;
            }
        }

        return answer;
    }
}

