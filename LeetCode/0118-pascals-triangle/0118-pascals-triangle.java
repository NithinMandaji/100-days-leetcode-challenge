class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> li = new ArrayList<>();

        for (int i = 0; i < numRows; i++) {
            List<Integer> la = new ArrayList<>();

            for (int j = 0; j <= i; j++) {
                if (j == 0 || j == i) {
                    la.add(1);
                } else {
                    List<Integer> prev = li.get(i - 1);
                    la.add(prev.get(j - 1) + prev.get(j));
                }
            }

            li.add(la);
        }

        return li;
    }
}