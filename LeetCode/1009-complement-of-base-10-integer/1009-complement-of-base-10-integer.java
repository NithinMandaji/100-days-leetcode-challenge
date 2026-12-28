class Solution {
    public int bitwiseComplement(int n) {
        if (n == 0) return 1;

        int m = 0;
        int x = n;

        while (x != 0) {
            m = (m << 1) | 1;
            x = x >> 1;
        }

        return n ^ m;
    }
}