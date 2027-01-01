class Solution {
    public int[] evenOddBit(int n) {
        int even=0;
        int odd=0;
        int ind=0;
        int x=0;
        while(n!=0){
            x=n&1;
            if(x==1&&ind%2==0){
                even++;
            }
            else if(x==1&&ind%2!=0){
                odd++;
            }
            n=n>>1;
            ind++;
        }
        return new int []{even,odd};
    }
}