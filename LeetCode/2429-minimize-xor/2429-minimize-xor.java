class Solution {
    public int minimizeXor(int num1, int num2) {
        int n = Integer.bitCount(num2);
        int num = 0;

        for (int i = 31; i >= 0 && n > 0; i--) {
            if ((num1 & (1 << i)) != 0) {
                num |= (1 << i);
                n--;
            }
        }

        for (int i = 0; i < 32 && n > 0; i++) {
            if ((num & (1 << i)) == 0) {
                num |= (1 << i);
                n--;
            }
        }

        return num;
    }
}