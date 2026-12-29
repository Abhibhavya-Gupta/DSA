class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
     //We have to return the maximum value of the min. distance array (as in dijkstra)
     List<List<int[]>> adj = new ArrayList<>();
     for(int i=0;i<=n;i++) //= for 1 based indexing
     {
        adj.add(new ArrayList<>());
     }
     for(int[] trip:times)
     {
        int u=trip[0];
        int v=trip[1];
        int t=trip[2];
        adj.get(u).add(new int[]{v,t});

     }
     int minTimes[] = new int[n+1];
     Arrays.fill(minTimes,Integer.MAX_VALUE);
     minTimes[k]=0;
     PriorityQueue<int[]> pq = new  PriorityQueue<>((a,b)->a[0]-b[0]);
     pq.offer(new int[]{0,k});

     while(!pq.isEmpty())
     {
        int[] pair = pq.poll();

        int currTime = pair[0];
        int node = pair[1];

        if(currTime> minTimes[node]) continue; // > because we dont want to skip src node otherwise >= would also work

        for(int[] nei_pair:adj.get(node))
        {
            int nei = nei_pair[0];
            int time = nei_pair[1];
            int totalTime = currTime + time;

            if(totalTime < minTimes[nei])
            {
                minTimes[nei]=totalTime;
                pq.offer(new int[]{totalTime,nei});
            }  
        }

     }
     int maxInMinTimes = Integer.MIN_VALUE;
     for(int i=1;i<=n;i++)
     {
        int t=minTimes[i];
        if(t==Integer.MAX_VALUE) return -1;
        
        maxInMinTimes = Math.max(maxInMinTimes,t);
     }
     return maxInMinTimes;
    }
}