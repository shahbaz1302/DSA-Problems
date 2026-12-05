class Solution {
    public boolean canPartition(int[] nums) {
        int totalSum=0;
        for(int num:nums) totalSum+=num;
        if(totalSum%2==1) return false;
        int target=totalSum/2;
        return spaceOptimized(target,nums);
    }

    public boolean spaceOptimized(int target,int[] arr){
        int n=arr.length;
        boolean[] prev=new boolean[target+1];
        prev[0]=true;
        if(arr[0]<=target) prev[arr[0]]=true;
        for(int i=1;i<n;i++){
            boolean[] cur=new boolean[target+1];
            cur[0]=true;
            for(int j=1;j<=target;j++){
                boolean notTake=prev[j];
                boolean take=false;
                if(j>=arr[i]) take=prev[j-arr[i]];
                cur[j]=notTake || take;
            }
            prev=cur;
        }
        return prev[target];
    }
}