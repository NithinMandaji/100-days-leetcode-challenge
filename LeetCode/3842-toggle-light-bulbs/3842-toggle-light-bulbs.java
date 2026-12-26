class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        LinkedList<Integer> li=new LinkedList<>();
        for(int i=0;i<101;i++){
            li.add(0);
        }
        for(int i:bulbs){
            int a=li.get(i);
            if(a==1){
                li.set(i,0);
            }
            else{
                li.set(i,1);

            }

        }
        List<Integer> ans = new ArrayList<>();
        for(int i = 1; i <= 100; i++) {
            if(li.get(i) == 1) {
                ans.add(i);
            }
        }

        return ans;
    }

    }
