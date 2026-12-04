class Solution {
    public int minimumTotal(List<List<Integer>> triangle) {
        int n = triangle.size();
        int[] front=new int[n];
        for(int k=0;k<n;k++) front[k]=triangle.get(n-1).get(k);
        for(int i=n-2;i>=0;i--){
            int[] cur=new int[n];
            for(int j=i;j>=0;j--){
                int down=triangle.get(i).get(j)+front[j];
                int right=triangle.get(i).get(j)+front[j+1];
                cur[j]=Math.min(down,right);
            }
            front=cur;
        }
        return front[0];
    }
}