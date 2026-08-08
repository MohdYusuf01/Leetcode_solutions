class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

        Map<String, List<String>> map = new HashMap<>();

        for (String word : strs) {

            int[] count = new int[26];

            // Count each character
            for (char c : word.toCharArray()) {
                count[c - 'a']++;
            }

            // Create a unique key
            StringBuilder key = new StringBuilder();

            for (int i = 0; i < 26; i++) {
                key.append('#');
                key.append(count[i]);
            }

            // Put word into its anagram group
            map.computeIfAbsent(key.toString(), k -> new ArrayList<>())
               .add(word);
        }

        return new ArrayList<>(map.values());
    }
}
