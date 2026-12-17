class Solution {
    public int maxSubArray(int[] nums) {
        int n = nums.length;
        int dp[] = new int[n];
        if(n==1) return nums[0];
        int ans=nums[0];// or Integer.Min_Value
        dp[0]=nums[0];
        for(int i=1;i<n;i++)
        {
            // start a new subarray or extend prev subarray
            dp[i]=Math.max(nums[i],dp[i-1]+nums[i]);
            ans=Math.max(ans,dp[i]);
        }
        return ans;
    }
}




















//int max=Integer.MIN_VALUE;
        // int n=nums.length;
        // int temp=0;
        // for(int i=0;i<n;i++)
        // {
        //     temp=Math.max(nums[i],temp+nums[i]);
        //     max=Math.max(max,temp);
          
        // }
        // return max;