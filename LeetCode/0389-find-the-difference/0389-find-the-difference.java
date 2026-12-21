
import java.util.*;

class Solution {
    public char findTheDifference(String s, String t) {
        HashMap<Character, Integer> li = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            li.put(ch, li.getOrDefault(ch, 0) + 1);
        }

        for (int j = 0; j < t.length(); j++) {
            char h = t.charAt(j);

            if (!li.containsKey(h) || li.get(h) == 0) {
                return h;
            }

            li.put(h, li.get(h) - 1);
        }

        return ' ';
    }
}
