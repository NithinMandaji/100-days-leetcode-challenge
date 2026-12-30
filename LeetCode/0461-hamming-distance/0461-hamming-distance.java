class Solution {
    public int hammingDistance(int x, int y) {
        int cnt = 0;
        int c = 0;
        int d = 0;

        int a = Math.max(x, y);
        int b = Math.min(x, y);

        while (a != 0) {
            c = a & 1;
            d = b & 1;

            if (c != d) {
                cnt++;
            }

            a = a >> 1;
            b = b >> 1;
        }

        return cnt;
    }
}