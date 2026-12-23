class Solution {
    int m,n;
    public int numEnclaves(int[][] grid) {
       int ans=0;
       m=grid.length;
       n=grid[0].length;

       for(int i=0;i<m;i++)
       {
            for(int j=0;j<n;j++)
            {
                if(grid[i][j]==1) 
                {
                    int res=dfs(grid,i,j,0);
                    ans+= res==-1?0:res;
                }
            }
       }
       return ans;
    }
    public int dfs(int[][] grid,int r,int c,int num)
    {
        if(r<0 || c<0 || r==m || c==n) return -1;

        if(grid[r][c]==0) return 0;
        
        grid[r][c]=0;

        int right=dfs(grid,r,c+1,num);
        int left=dfs(grid,r,c-1,num);
        int up=dfs(grid,r-1,c,num);
        int down=dfs(grid,r+1,c,num);

        if(right==-1 || left==-1 || up==-1 || down==-1) return -1;

        return right + left + up + down + 1;


    }
}