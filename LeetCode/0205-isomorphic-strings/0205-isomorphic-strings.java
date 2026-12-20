import java.util.*;

class Solution {
    public boolean isIsomorphic(String s, String t) {

        HashMap<Character, Integer> map1 = new HashMap<>();
        HashMap<Character, Integer> map2 = new HashMap<>();

        if (s.length() != t.length()) {
            return false;
        }

        int id1 = 1;
        int id2 = 1;

        for (int i = 0; i < s.length(); i++) {

            char ch1 = s.charAt(i);
            char ch2 = t.charAt(i);

            if (!map1.containsKey(ch1)) {
                map1.put(ch1, id1++);
            }

            if (!map2.containsKey(ch2)) {
                map2.put(ch2, id2++);
            }

            if (!map1.get(ch1).equals(map2.get(ch2))) {
                return false;
            }
        }

        return true;
    }
}