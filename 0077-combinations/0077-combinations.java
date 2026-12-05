class Solution {
    //ek current list ka istemal karo and usko hi modify karo
    public List<List<Integer>> combine(int n, int k) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> current=new ArrayList<>();
        
        backtrack(ans,current,1,k,n);
        return ans;
    }

    void backtrack(List<List<Integer>> ans,List<Integer> current, int start,int k,int n)
    {
        if(current.size()==k)
        {
            ans.add(new ArrayList<>(current));
            return;
        }
       for(int i = start;i<=n;i++)
       {
        current.add(i);
        backtrack(ans,current,i+1,k,n);
        current.remove(current.size()-1); // jo add kra tha usko remove karo BACKTRACK
       }
        
    }

}