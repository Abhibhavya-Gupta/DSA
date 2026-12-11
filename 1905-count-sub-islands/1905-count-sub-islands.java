class Solution {
     //In simple words: In grid 2, a proper island which we are getting should also be present in grid 1. That would be considered as a sub-island.
    //If some part of an island in grid 2 is present in grid 1, that won't be considered as a sub-island. 
        
    int m,n;
    public int countSubIslands(int[][] grid1, int[][] grid2) {
       //Approach 1: Traverse in the 2nd grid and while applying DFS we are going to every 1's. We will also comparew with grid 1 at the same time. If the path we are traversing in grid 2 is not present in grid 1 (for example, at any (r,c), if in grid 2 there is 1 and in grid 1 there is 0), then we will return false. Otherwise we will return true at the end of the completion of an island.
       int num=0;
       m=grid2.length;
       n=grid2[0].length;

       for(int i=0;i<m;i++)
       {
            for(int j=0;j<n;j++)
            {
                if(grid2[i][j]==1 && dfs(grid1,grid2,i,j)) num++;
            }
       }
       return num;

    }
    public boolean dfs(int[][] grid1, int[][] grid2,int r,int c)
    {
        if(r>=m || c>=n || r<0 || c<0 || grid2[r][c]==0) return true;
        
        grid2[r][c]=0;

        //our version correctly explores the entire island before deciding whether it is a sub-island.
        
        boolean right=dfs(grid1,grid2,r,c+1);
        boolean left=dfs(grid1,grid2,r,c-1);
        boolean up=dfs(grid1,grid2,r-1,c);
        boolean down=dfs(grid1,grid2,r+1,c);

        //Earlier I was checking only right and down directions but the question tells us to check all four directions as an island can be dispersed or diverged in all four directions. So we have to check all four directions. 
        
        if(grid1[r][c]==0) return false;

        return right && left && up && down;
  
       
    }
}
