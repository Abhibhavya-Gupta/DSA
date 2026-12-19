class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        //To complete all the courses there must not be a cycle in the graph. i.e. no circular dependency of courses 
        //This question now boils down to checking if a cycle exists in a directed graph or not. 

         List<List<Integer>> adj = new ArrayList<>();
         int isvis[] = new int[numCourses]; // 0 : not vis, 1: visited in curr dfs, 2: completely vis
         for(int i=0;i<numCourses;i++)
         {
            adj.add(new ArrayList<>());
         }
         for(int[] pair: prerequisites)
         {
            adj.get(pair[0]).add(pair[1]); //keeping in topo sorting order 
         }

         for(int i=0;i<numCourses;i++)
         {
           if(isvis[i]==0 && !dfs(adj,i,isvis)){
            return false;
           }
         }
         return true;
          
    }
    public boolean dfs(List<List<Integer>> adj, int start,int isvis[])
    {
        if(isvis[start]==1) return false;
        if(isvis[start]==2) return true;

        isvis[start]=1;
        boolean ans=true;
        for(int node : adj.get(start))
        {

            if(!dfs(adj, node, isvis)){
                return false;
            }
        }
        isvis[start]=2;
        return true;
    }
}