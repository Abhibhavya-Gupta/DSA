class Solution {
    public int jump(int[] nums) {
        int n=nums.length;
        int dp[]=new int[n];
        Arrays.fill(dp,Integer.MAX_VALUE);

        //---top down approach---
        // dp[0]=0;

        // for(int i=1;i<n;i++)
        // {
        //     for(int j=0;j<i;j++)
        //     {
        //         if(j + nums[j]>=i)
        //         {
        //             dp[i]=Math.min(dp[i],dp[j]+1);
        //         }
        //     }

        // }
        // return dp[n-1];

        //---bottom up approach---

        // dp[n-1]=0;
        // for(int i=n-2;i>=0;i--)
        // {
        //     for(int j=1;j<=nums[i];j++)
        //     {
        //         if(i+j <= n-1 && dp[i+j]!=Integer.MAX_VALUE)
        //         dp[i]=Math.min(dp[i], dp[i+j]+1);
        //     }
        // }
        // return dp[0];


        //Optimal Greedy solution - BFS without the queue.
       
        int jumps=0;
        int farthest =0;
        int currentEnd=0;

        for(int i=0;i<n-1;i++)
        {
            
            farthest=Math.max(farthest, i+nums[i]);//farthest we can jump from here
            if(farthest>=n-1) return jumps+1; //check if we can reach the end 

            if(currentEnd==i) // jo hum max jump kr skte the uska threshold yaa pr pura hua
            {
                jumps++;
                currentEnd=farthest;
            }
        }
        
        return jumps;
    }
}