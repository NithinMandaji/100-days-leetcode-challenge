
class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        long sum = 0;

        for (int left = 0; left < n; left++) {
            int max = nums[left];
            int min = nums[left];

            for (int right = left; right < n; right++) {
                max = Math.max(max, nums[right]);
                min = Math.min(min, nums[right]);

                sum += (long) max - min;
            }
        }

        return sum;
    }
}
