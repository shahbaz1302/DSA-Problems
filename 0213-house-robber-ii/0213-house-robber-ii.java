class Solution {
    public int rob(int[] nums) {
        int n=nums.length;
        if(n==1) return nums[0];
        int excludeLast=helper(0,n-2,nums);
        int excludeFirst=helper(1,n-1,nums);
        return Math.max(excludeLast,excludeFirst);
    }

    public int helper(int start,int end,int[] nums) {
        int prev1=nums[start];
        int prev2=0;
        for(int i=start+1;i<=end;i++){
            int pick=nums[i]+prev2;
            int notPick=prev1;
            int cur=Math.max(pick,notPick);
            prev2=prev1;
            prev1=cur;
        }
        return prev1;
    }
}