class Solution {
    public int countServers(int[][] grid) {
        int m=grid.length;
        int n=grid[0].length;
        int count=0;
       // boolean row[]=new boolean[grid.length];
        for(int i=0;i<m;i++)
        for(int j=0;j<n;j++)
        if(grid[i][j]==1)
        {

            boolean f=false;
            for(int k=0;k<m;k++)
            if(grid[k][j]==1 && k!=i)
            {f=true;
            break;}
            for(int k=0;k<n;k++)
            if(grid[i][k]==1 && k!=j)
            {f=true;
            break;}
            if(f)
            count++;
        }
        return count;
    }
}