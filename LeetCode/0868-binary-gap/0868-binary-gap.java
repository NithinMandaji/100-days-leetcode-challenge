class Solution {
    public int binaryGap(int n) {
        int max = 0;
        int cnt = -1;

        while (n > 0) {
            int x = n & 1;

            if (x == 1) {
                if (cnt > max) {
                    max = cnt;
                }
                cnt = 0;
            }

            if (cnt != -1) {
                cnt++;
            }

            n = n >> 1;
        }

        return max;
    }
}