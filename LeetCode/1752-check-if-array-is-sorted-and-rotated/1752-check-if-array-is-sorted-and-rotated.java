
import java.util.Arrays;

class Solution {
    public boolean check(int[] nums) {
        int[] b = Arrays.copyOf(nums, nums.length);
        Arrays.sort(b);

        int n = nums.length;

        if (Arrays.equals(b, nums)) {
            return true;
        }

        for (int i = 0; i < n; i++) {
            int x = b[0];

            for (int j = 0; j < n - 1; j++) {
                b[j] = b[j + 1];
            }

            b[n - 1] = x;

            if (Arrays.equals(b, nums)) {
                return true;
            }
        }

        return false;
    }
}
