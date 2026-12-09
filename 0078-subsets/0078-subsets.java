class Solution {
    //In this way, we can solve the LeetCode 90 problem, that is, Subset 2, but we can also use the main approach for this problem, that is, the skip-it-or-take-it approach.
    public List<List<Integer>> subsets(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> ans = new ArrayList<>();
        helper(ans, new ArrayList<>(), nums, 0);
        return ans;
    }
    void helper(List<List<Integer>> ans,List<Integer> l,int[] nums,int i)
    {
        ans.add(new ArrayList<>(l));//the time complexity for this problem is O(n.2^n), as copying each element from the current list to the answer list takes n time, or linear time. 

        int start=i;
        for(int ind=i;ind<nums.length;ind++)
        {
            if(ind>start && nums[ind]==nums[ind-1]) continue;

            l.add(nums[ind]);
            helper(ans,l,nums,ind+1);
            l.remove(l.size()-1);

        }
    }
}
