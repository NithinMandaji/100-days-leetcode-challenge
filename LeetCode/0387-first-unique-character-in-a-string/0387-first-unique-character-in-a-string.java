class Solution {
    public int firstUniqChar(String s) {
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (s.indexOf(ch) == i && s.lastIndexOf(ch) == i) {
                return i;
            }
        }
        return -1;
    }
}