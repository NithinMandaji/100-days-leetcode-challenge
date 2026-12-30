import java.util.*;

class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String, Integer> ha = new HashMap<>();

        for (int i = 0; i < arr.length; i++) {
            ha.put(arr[i], ha.getOrDefault(arr[i], 0) + 1);
        }

        int n = 0;

        for (String i : arr) {
            if (ha.get(i) == 1) {
                n++;
            }

            if (n == k) {
                return i;
            }
        }

        return "";
    }
}