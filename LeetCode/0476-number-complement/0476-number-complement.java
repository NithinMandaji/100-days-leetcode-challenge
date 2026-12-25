class Solution {
    public int findComplement(int num) {
        int l = 32 - Integer.numberOfLeadingZeros(num);
        l=(1<<l)-1;
        l=num^l;
        return l;
    }
}