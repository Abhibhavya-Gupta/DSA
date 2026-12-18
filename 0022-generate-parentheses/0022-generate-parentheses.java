class Solution {
    //technique : try open count and close count variables inside the recursive fn and manage those variables accordingly.
    Map<String, List<String>> dp;
    public List<String> generateParenthesis(int n) {
      dp= new HashMap<>();
      return helper(n,0,0); 
    }
    public List<String> helper(int n,int open,int close)
    {
        String key = open + "," + close;

        if(dp.containsKey(key))
        {
            return dp.get(key);
        }

        List<String> ans = new ArrayList<>();

        if(open==n && close==n)
        {
            ans.add("");
            return ans;
        }
        
        if(open<n)
        {
            for(String s : helper(n,open+1,close))
                ans.add( "(" + s);
            
        }
        if(close<open){
            for(String s : helper(n,open,close+1))
                ans.add( ")" + s);
            
        }
        dp.put(key,ans);
        return ans;

    }
}