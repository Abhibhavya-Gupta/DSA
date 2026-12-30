class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        List<List<Integer>> adj = new ArrayList<>();
        int n=numCourses;
        for(int i=0;i<n;i++)
        {
            adj.add(new ArrayList<>());
        }
        for(int[] pair:prerequisites)
        {
            int u=pair[1];
            int v=pair[0];
            adj.get(u).add(v);
        }
        int vis[] = new int[n]; // 0 1 2
        Stack<Integer> stack = new Stack<>();
        
        for(int i=0;i<n;i++)
        {
            if(vis[i]==0 && !dfs(i,adj,vis,stack))
            {
                return new int[]{};
            }
        }

        int[] schedule = new int[n];
        int i=0;
        while(!stack.isEmpty())
        {
            schedule[i]=stack.pop();
            i++;
        }
        return schedule;
    }
    public boolean dfs(int src, List<List<Integer>> adj, int[] vis, Stack<Integer> stack)
    {
        if(vis[src]==1) return false;

        if(vis[src]==2) return true;//this condition prevents already visited/completed nodes from being visited again. 

        vis[src]=1;
        for(int nei:adj.get(src))
        {
            if(!dfs(nei,adj,vis,stack)) return false;
        }
        
        vis[src]=2;
        stack.push(src);
        
        return true;
    }
}