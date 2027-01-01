class Solution {
    public int subarrayBitwiseORs(int[] arr) {
        HashSet<Integer> ans = new HashSet<>();
        HashSet<Integer> prev = new HashSet<>();

        for (int x : arr) {
            HashSet<Integer> curr = new HashSet<>();

            curr.add(x);

            for (int val : prev) {
                curr.add(val | x);
            }

            ans.addAll(curr);
            prev = curr;
        }

        return ans.size();
    }
}