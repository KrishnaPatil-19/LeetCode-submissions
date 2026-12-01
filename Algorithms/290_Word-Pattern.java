class Solution {
    public boolean wordPattern(String pattern, String s) {
        String[] words = s.split(" ");

        if (words.length != pattern.length()) {
            return false;
        }

        HashMap<Character, String> mapPattern = new HashMap<>();
        HashMap<String, Character> mapWord = new HashMap<>();

        for (int i = 0; i < pattern.length(); i++) {
            char ch = pattern.charAt(i);
            String word = words[i];

            if (mapPattern.containsKey(ch) && !mapPattern.get(ch).equals(word)) {
                return false;
            }

            if (mapWord.containsKey(word) && !mapWord.get(word).equals(ch)) {
                return false;
            }

            mapPattern.put(ch, word);
            mapWord.put(word, ch);
        }

        return true;
    }
}