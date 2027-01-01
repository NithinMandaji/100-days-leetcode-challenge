class Solution {
    public int findKOr(int[] a,int k){
        int v=0;
        for(int i=0;i<31;i++){
            int n=0;
            for(int x:a)
            n+=(x>>i)&1;
            if(n>=k)v|=1<<i;
            }
            return v;
            }
            }