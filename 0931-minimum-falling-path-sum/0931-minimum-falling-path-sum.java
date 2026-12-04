class Solution {
    public int minFallingPathSum(int[][] matrix) {
        int n=matrix.length;
        int[] prev=new int[n];
        for(int j=0;j<n;j++) prev[j]=matrix[0][j];
        for(int i=1;i<n;i++){
            int[] curr=new int[n];
            for(int j=0;j<n;j++){
                int up=matrix[i][j]+prev[j];
                int leftDiagonal=matrix[i][j];
                if(j-1>=0) leftDiagonal+=prev[j-1];
                else leftDiagonal+=(int)1e9;
                int rightDiagonal=matrix[i][j];
                if(j+1<n) rightDiagonal+=prev[j+1];
                else rightDiagonal+=(int)1e9;
                curr[j]=Math.min(Math.min(up,leftDiagonal),rightDiagonal);
            }
            prev=curr;
        }
        int maxi=prev[0];
        for(int j=0;j<n;j++){
            maxi=Math.min(maxi,prev[j]);
        }
        return maxi;
    }
}