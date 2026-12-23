import java.util.*;

class Solution {
    public int majorityElement(int[] nums) {
        HashMap<Integer, Integer> ha = new HashMap<>();

        int a = nums.length / 2;

        for (int i = 0; i < nums.length; i++) {
            ha.put(nums[i], ha.getOrDefault(nums[i], 0) + 1);
        }

        for (int j : ha.values()) {
            if (j > a) {
                for (int key : ha.keySet()) {
                    if (ha.get(key) == j) {
                        return key;
                    }
                }
            }
        }

        return -1;
    }
}