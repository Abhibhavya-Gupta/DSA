class Solution {
    List<List<Integer>> ans=new ArrayList<>();
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        helper(candidates,target, new ArrayList<>(),0);
        return ans;
    }                                  
    public void helper(int[] cand,int t,List<Integer> list,int index)
    {                                                      //-> keeping an index variable so that from rth recursion call we only see/use next candidates => basically agar hum niche jo loop hai usko everytime i=0 se start krte to permutations generate ho jaate => usko remove krne k liye taaki sirf unique combinations hi aaye humne i=index se start kiya hai
        if(t==0)
        {
             ans.add(new ArrayList<>(list));
            //if we do not create a new List here then due to multiple ref. of list object, if we modify list in any recursion call => the ans will be modified
            //Here we are creating a SHALLOW COPY of list object => list and list1 are two diff heap objects
            return;
           
        }
        if(t<0 || index==cand.length)
        {
            return;
        }
        Integer prev=null;
        for(int i=index;i<cand.length;i++){
            
            if(prev!=null &&prev==cand[i]) continue; //since we have sorted the elements and we don't want duplicate tuples(paths). If we start at say, i = 0, we get 1 and we traverse through 1, 2, and 5. We get 8. Then the first index is also 1 so we don't want this 1 to traverse the same path. We will skip this 1. 
            list.add(cand[i]);

            helper(cand,t-cand[i],list,i+1);

            //undo the change ( ie remove the elem which we added before the recursion) => Backtracking
            list.remove(list.size()-1);
            prev=cand[i];

        }
    }
    }
