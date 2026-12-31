class Solution {
    public int numTrees(int n) {
        if(n==0 || n==1) return 1;

        int totalTrees=0;
        for(int i=1;i<=n;i++)
        {
            int rightNodes = n-i;
            int leftNodes = i-1;
            totalTrees+= numTrees(leftNodes) * numTrees(rightNodes);
        }

        return totalTrees;
    }
}