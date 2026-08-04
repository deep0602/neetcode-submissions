class Solution {
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        int dp[][]=new int[obstacleGrid.length+1][obstacleGrid[0].length+1];
        dp[1][1]=1;
        for(int i=0;i<obstacleGrid.length;i++)
        for(int j=0;j<obstacleGrid[0].length;j++)
        if(obstacleGrid[i][j]==1)
        dp[i+1][j+1]=0;
        else
        dp[i+1][j+1]+=dp[i][j+1]+dp[i+1][j];
        return dp[dp.length-1][dp[0].length-1];
    }
}