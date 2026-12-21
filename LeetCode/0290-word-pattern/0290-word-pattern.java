
import java.util.*;

class Solution {
    public boolean wordPattern(String pattern, String s) {
        String[] x = s.split(" ");

        if (pattern.length() != x.length) {
            return false;
        }

        HashMap<Character, String> li = new HashMap<>();
        HashMap<String, Character> lo = new HashMap<>();

        for (int i = 0; i < pattern.length(); i++) {
            char ch = pattern.charAt(i);
            String word = x[i];

            if (li.containsKey(ch)) {
                if (!li.get(ch).equals(word)) {
                    return false;
                }
            } else {
                li.put(ch, word);
            }

            if (lo.containsKey(word)) {
                if (lo.get(word) != ch) {
                    return false;
                }
            } else {
                lo.put(word, ch);
            }
        }

        return true;
    }
}
