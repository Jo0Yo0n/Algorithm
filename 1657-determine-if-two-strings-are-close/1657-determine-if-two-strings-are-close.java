class Solution {
    public boolean closeStrings(String word1, String word2) {
        int[] word1Map = new int[26];
        int[] word2Map = new int[26];

        if (word1.length() != word2.length()) {
            return false;
        }
        int length = word1.length();

        for (int i = 0; i < length; i++) {
            word1Map[word1.charAt(i) - 'a']++;
        }
        for (int i = 0; i < length; i++) {
            word2Map[word2.charAt(i) - 'a']++;
        }

        for (int i = 0; i < 26; i++) {
            if ((word1Map[i] != 0) != (word2Map[i] != 0)) {
                return false;
            }
        }

        Arrays.sort(word1Map);
        Arrays.sort(word2Map);
        return Arrays.equals(word1Map, word2Map);
    }
}
