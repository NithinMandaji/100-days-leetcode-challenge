class Solution {
    public int sumIndicesWithKSetBits(List<Integer> nums, int k) {
        int sum =0;
        for(int i=0;i<nums.size();i++){
            int val =i;
            int c=0;

            while(val>0){
                int bit = (val&1);
                c+=bit;
                val = val>>1;
            }
            if(c==k) sum += nums.get(i);
        }

        return sum;
        
    }
}