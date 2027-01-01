/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public List<TreeNode> generateTrees(int n) {
        return getAllTrees(1,n);
    }
    public List<TreeNode> getAllTrees(int start, int end)
    {         
        List<TreeNode> ans = new ArrayList<>();

        if(start>end){
            ans.add(null);
            return ans;
        }
        if(start==end)
        {
            ans.add(new TreeNode(start));
            return ans;
        }
       
        for(int i=start;i<=end;i++) //one by one we will change the root value
        {
            TreeNode newRoot = new TreeNode(i);

           List<TreeNode> rightSubTrees = getAllTrees(i+1,end);
           List<TreeNode> leftSubTrees = getAllTrees(start,i-1);
    
          //attach all left and right possibilities to root node (VIP point, is mein hi mistake kri thi)
           for(TreeNode l:leftSubTrees)
           {
             for(TreeNode r:rightSubTrees)
            {
                TreeNode node = new TreeNode(i);
                node.left=l;
                node.right=r;
                ans.add(node);   
            }

           }
          
        }
        return ans;
    }
}