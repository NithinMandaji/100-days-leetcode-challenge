class Solution {
    public String addBinary(String a, String b) {
        int n=Math.max(a.length(),b.length());
        int carry=0;
         StringBuilder sum =new StringBuilder();
        int i=a.length()-1;
        int j=b.length()-1;
        while(i>=0||j>=0||carry>0){
            int x=(i>=0)?a.charAt(i)-'0':0;
            int y=(j>=0)?b.charAt(j)-'0':0;
            sum.append((x+y+carry)%2);
            carry=(x+y+carry)/2;
            i--;
            j--;
            

        }
        return sum.reverse().toString();

    }
}