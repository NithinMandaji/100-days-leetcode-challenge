
class Solution {
    public String reverseVowels(String s) {
        StringBuilder sb = new StringBuilder(s);

        int left = 0;
        int ri = s.length() - 1;

        while (left < ri) {
            char ch = sb.charAt(left);
            char h = sb.charAt(ri);

            if ((ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'||ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U') &&
                (h=='a'||h=='e'||h=='i'||h=='o'||h=='u'||h=='A'||h=='E'||h=='I'||h=='O'||h=='U')) {

                sb.setCharAt(left, h);
                sb.setCharAt(ri, ch);
                left++;
                ri--;
            }
            else if (!(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'||ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U')) {
                left++;
            }
            else {
                ri--;
            }
        }

        return sb.toString();
    }
}
