class Solution {
    //technique : try open count and close count variables inside the recursive fn and manage those variables accordingly.
    public List<String> generateParenthesis(int n) {
        List<String> ans = new ArrayList<>();
        helper(n,0,0,ans,"");
        return ans;
    }
    public void helper(int n,int open,int close,List<String> ans,String p)
    {
        if(open==n && close==n)
        {
            ans.add(p);
            return;
        }
        if(open>close && open<n)
        {
            helper(n,open+1,close,ans,p+"(");
            helper(n,open,close+1,ans,p+")");
        }
        else if(open>close && open==n)
        {
            helper(n,open,close+1,ans,p+")");
        }
        else helper(n,open+1,close,ans,p+"(");


    }
}
