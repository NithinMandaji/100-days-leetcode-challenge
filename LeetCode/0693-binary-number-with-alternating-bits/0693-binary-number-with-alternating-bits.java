class Solution {
    public boolean hasAlternatingBits(int n) {
        int a = 0;
        int i = 0;
        int[] arr = new int[32];

        while(n != 0) {
            a = n % 2;
            n /= 2;
            arr[i] = a;
            i++;
        }

        for(int j = 0; j < i-1; j++) {
            if(arr[j] == arr[j+1]) {
                return false;
            }
        }

        return true;
    }
}