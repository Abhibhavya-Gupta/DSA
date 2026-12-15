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
        dp[n-1]=0;
        for(int i=n-2;i>=0;i--)
        {
            for(int j=1;j<=nums[i];j++)
            {
                if(i+j <= n-1 && dp[i+j]!=Integer.MAX_VALUE)
                dp[i]=Math.min(dp[i], dp[i+j]+1);
            }
        }
        return dp[0];
    }
}