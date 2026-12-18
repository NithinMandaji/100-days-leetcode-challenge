class Solution {
    public int[] rearrangeArray(int[] nums) {
        int[] arr = new int[nums.length];

        int red = 1;
        int blue = 0;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] < 0) {
                arr[red] = nums[i];
                red += 2;
            } else {
                arr[blue] = nums[i];
                blue += 2;
            }
        }

        return arr;
    }
}