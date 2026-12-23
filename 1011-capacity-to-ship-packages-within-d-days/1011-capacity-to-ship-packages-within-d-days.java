class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int min=0;
        int max=0;
        for(int i:weights){
            min=Math.max(i,min);
            max+=i;
        }
        int ans=max;
        while(min<=max){
            int capacity=(min+max)/2;
            int taken_days=1;
            int curr_weight=0;
            for(int i:weights){
                curr_weight+=i;
                if(curr_weight>capacity){
                    taken_days+=1;
                    curr_weight=i;
                }
            }
            if(taken_days<=days){
                ans=capacity;
                max=capacity-1;
            }
            else{
                min=capacity+1;
            }
        }
        return ans;
    }
}
