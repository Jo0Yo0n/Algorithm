class Solution {
    public boolean closeStrings(String word1, String word2) {
        Map<Character, Integer> word1Map = new HashMap<>();
        Map<Character, Integer> word2Map = new HashMap<>();

        if (word1.length() != word2.length()) {
            return false;
        }

        for (char c : word1.toCharArray()) {
            word1Map.put(c, word1Map.getOrDefault(c, 0) + 1);
        }
        for (char c : word2.toCharArray()) {
            word2Map.put(c, word2Map.getOrDefault(c, 0) + 1);
        }

        if (!word1Map.keySet().equals(word2Map.keySet())) {
            return false;
        }

        List<Integer> word1Array = new ArrayList<>();
        List<Integer> word2Array = new ArrayList<>();

        for (int value : word1Map.values()) {
            word1Array.add(value);
        }
        for (int value : word2Map.values()) {
            word2Array.add(value);
        }
        Collections.sort(word1Array);
        Collections.sort(word2Array);
        if (!word1Array.equals(word2Array)) {
            return false;
        }

        return true;
    }
}

// c: 1, a: 2, b: 3
// a: 1, b: 2, c: 3

// keySet이 같고, 빈도 ArrayList가 같으면 true