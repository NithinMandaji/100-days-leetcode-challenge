class Solution {
    public int countPrimeSetBits(int left, int right) {
        int cnt1=0;
        for(int i=left;i<=right;i++){
            int x=i;
            int cnt =0;
            while(x!=0){
                x=x&(x-1);
                cnt++;
            }
            if(cnt<=1){
                continue;
            }
            boolean found =true;
            for(int j=2;j*j<=cnt;j++){
                if(cnt%j==0){
                    found =false;
                }
            }
            if(found){
                cnt1++;
            }
        }
        return cnt1;
    }
}