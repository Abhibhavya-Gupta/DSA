class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        boolean boolArr[] = new boolean[nums.length];
        Arrays.fill(boolArr,true);
        calcPerms(ans,new ArrayList<>(),nums,boolArr);
        return ans;
    }
    public void calcPerms(List<List<Integer>> ans, List<Integer> curr,int[] nums, boolean[] boolArr)
    {
        if(curr.size() == nums.length)
        {
            List<Integer> l=new ArrayList<>(curr);
            ans.add(l);
            return;
        }
        for(int i=0;i<nums.length;i++)
        {
            if(boolArr[i]==false) continue; 

            curr.add(nums[i]);
            boolArr[i]=false;
            calcPerms(ans,curr,nums,boolArr);

            curr.remove(curr.size()-1);
            boolArr[i]=true;
        }
    }
}