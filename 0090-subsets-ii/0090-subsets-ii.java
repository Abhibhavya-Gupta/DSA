class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> ans = new ArrayList<>();
        helper(ans, new ArrayList<>(), nums, 0);
        return ans;
    }
    void helper(List<List<Integer>> ans,List<Integer> l,int[] nums,int i)
    {
        ans.add(new ArrayList<>(l));// [] [1] [1 2] [1 2 2] [2] [2 2]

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