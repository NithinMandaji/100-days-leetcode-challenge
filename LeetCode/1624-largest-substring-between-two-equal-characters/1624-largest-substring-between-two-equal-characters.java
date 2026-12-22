
class Solution {
    public int maxLengthBetweenEqualCharacters(String s) {
        int sum = 0;
        int max = -1;
        int n = 0;
        int m = 0;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            n = s.indexOf(ch);
            m = s.lastIndexOf(ch);

            sum = m - n;

            if (sum > max) {
                max = sum;
            }
        }

        return max - 1;
    }
}
