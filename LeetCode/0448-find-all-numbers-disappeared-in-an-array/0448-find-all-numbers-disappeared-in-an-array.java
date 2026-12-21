import java.util.*;

class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        HashSet<Integer> li = new HashSet<>();
        LinkedList<Integer> lo = new LinkedList<>();

        for (int i = 0; i < nums.length; i++) {
            li.add(nums[i]);
        }

        for (int j = 1; j <= nums.length; j++) {
            if (!li.contains(j)) {
                lo.add(j);
            }
        }

        return lo;
    }
}