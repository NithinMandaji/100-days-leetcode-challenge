class Solution {
    public int singleNumber(int[] nums) {
        HashMap<Integer,Integer> ha=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            ha.put(nums[i],ha.getOrDefault(nums[i],0)+1);
        }
        for(int i:ha.keySet()){
            int x=ha.get(i);
            if(x==1){
                return i;
            }
        }
        return -1;
    }
}