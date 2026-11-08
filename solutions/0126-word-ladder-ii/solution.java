
import java.util.*;

class Solution {

    public List<List<String>> findLadders(
        String beginWord,
        String endWord,
        List<String> wordList) {

        List<List<String>> result = new ArrayList<>();

        Set<String> wordSet = new HashSet<>(wordList);

        // If endWord is not present
        if (!wordSet.contains(endWord)) {
            return result;
        }

        // BFS queue
        Queue<String> queue = new LinkedList<>();
        queue.offer(beginWord);

        // Store distance of each word
        Map<String, Integer> distance = new HashMap<>();
        distance.put(beginWord, 0);

        // Store all shortest parents
        Map<String, List<String>> parents = new HashMap<>();

        int endDistance = -1;

        // BFS
        while (!queue.isEmpty()) {

            String word = queue.poll();

            int currentDistance = distance.get(word);

            // No need to explore deeper levels
            if (endDistance != -1 &&
                currentDistance >= endDistance) {
                break;
            }

            char[] chars = word.toCharArray();

            for (int i = 0; i < chars.length; i++) {

                char original = chars[i];

                for (char c = 'a'; c <= 'z'; c++) {

                    if (c == original) {
                        continue;
                    }

                    chars[i] = c;

                    String nextWord = new String(chars);

                    if (wordSet.contains(nextWord)) {

                        int nextDistance = currentDistance + 1;

                        // First time discovering this word
                        if (!distance.containsKey(nextWord)) {

                            distance.put(nextWord, nextDistance);

                            queue.offer(nextWord);

                            parents.put(
                                nextWord,
                                new ArrayList<>()
                            );
                        }

                        // Add every shortest parent
                        if (distance.get(nextWord) == nextDistance) {

                            parents.get(nextWord).add(word);

                        }

                        if (nextWord.equals(endWord)) {
                            endDistance = nextDistance;
                        }
                    }
                }

                chars[i] = original;
            }
        }

        // If endWord was never reached
        if (!distance.containsKey(endWord)) {
            return result;
        }

        // DFS to generate all shortest paths
        List<String> path = new ArrayList<>();
        path.add(endWord);

        buildPaths(
            endWord,
            beginWord,
            parents,
            path,
            result
        );

        return result;
    }

    // Backtracking
    private void buildPaths(
        String word,
        String beginWord,
        Map<String, List<String>> parents,
        List<String> path,
        List<List<String>> result) {

        // Reached starting word
        if (word.equals(beginWord)) {

            List<String> sequence = new ArrayList<>(path);

            Collections.reverse(sequence);

            result.add(sequence);

            return;
        }

        // Explore all shortest parents
        if (!parents.containsKey(word)) {
            return;
        }

        for (String parent : parents.get(word)) {

            path.add(parent);

            buildPaths(
                parent,
                beginWord,
                parents,
                path,
                result
            );

            // Backtracking
            path.remove(path.size() - 1);
        }
    }
}

