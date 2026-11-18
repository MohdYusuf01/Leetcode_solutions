
class Solution {
    public String findReplaceString(String s, int[] indices,
                                    String[] sources, String[] targets) {

        int n = s.length();
        String[] replacement = new String[n];

        for (int j = 0; j < indices.length; j++) {
            int pos = indices[j];

            if (s.startsWith(sources[j], pos)) {
                replacement[pos] = targets[j];
            }
        }

        StringBuilder result = new StringBuilder();

        int i = 0;

        while (i < n) {
            if (replacement[i] != null) {

                result.append(replacement[i]);

                for (int j = 0; j < indices.length; j++) {
                    if (indices[j] == i &&
                        s.startsWith(sources[j], i)) {
                        i += sources[j].length();
                        break;
                    }
                }

            } else {
                result.append(s.charAt(i));
                i++;
            }
        }

        return result.toString();
    }
}

