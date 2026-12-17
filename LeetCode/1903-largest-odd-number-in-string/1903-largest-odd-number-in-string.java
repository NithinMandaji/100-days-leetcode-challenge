
class Solution {
    public String largestOddNumber(String num) {
        StringBuilder sb = new StringBuilder(num);
        int i = num.length() - 1;

        while (i >= 0) {
            int x = num.charAt(i) - '0';

            if (x % 2 == 0) {
                sb.deleteCharAt(i);
                i--;
            } else {
                return sb.toString();
            }
        }

        return "";
    }
}
