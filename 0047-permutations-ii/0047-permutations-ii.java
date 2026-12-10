class Solution {
    public List<List<Integer>> permuteUnique(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        boolean boolArr[] = new boolean[nums.length];
        Arrays.sort(nums);
        Arrays.fill(boolArr,true);

        calcPerms(ans,new ArrayList<>(),nums,boolArr,0);
        return ans;
    }
    public void calcPerms(List<List<Integer>> ans, List<Integer> curr,int[] nums, boolean[] boolArr,int level)
    {
        
        if(curr.size() == nums.length)
        {
            List<Integer> l=new ArrayList<>(curr);
            ans.add(l);
            return;
        }
        // if(start==nums.length ) return;

        for(int i=0;i<nums.length;i++)
        {
            if(boolArr[i]==false) continue; 
            
            if (i > 0 && nums[i] == nums[i - 1] && boolArr[i - 1] == true) continue;

            curr.add(nums[i]);
            boolArr[i]=false;
            calcPerms(ans,curr,nums,boolArr,level+1);

            curr.remove(curr.size()-1);
            boolArr[i]=true;
        }
    }
}