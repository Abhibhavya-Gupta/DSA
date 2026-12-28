class Solution {
    public boolean isBipartite(int[][] graph) { //adj list is given
        //A graph is bipartite if and only if there exists no odd-length cycle in the graph. 
        int n=graph.length;
        int vis[] = new int[n];
        int depth[] = new int[n]; // we are using the depth array for finding lenth of cycle because if we count through length variable through every recursion call(i.e len++), then the odds are we might end up getting far more length than the actual length of the cycle. 
        for(int i=0;i<n;i++)
        {
            if(vis[i]==0)
            {
                if(!isBip(i,graph,vis,-1,depth)) return false;
            }
        }
        return true;
         
    }
    public boolean isBip(int src,int[][] graph,int[] vis,int prevNode,int[] depth)
    {
        if(vis[src]==1) 
        {
            int length = depth[prevNode] - depth[src] + 1;
            if(length%2!=0) return false;
            else return true;
        }
        if(vis[src]==2) return true;
        if(prevNode!=-1)
        depth[src]=depth[prevNode]+1;

        vis[src]=1;
         for(int nei : graph[src])
         {
            if(prevNode==nei) continue;

            if(!isBip(nei,graph,vis,src,depth)) return false;
         }
         vis[src]=2;
         return true;
    }
}