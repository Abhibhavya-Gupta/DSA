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
    public TreeNode invertTree(TreeNode root) {
      if(root == null)
      {
        return null;
      }
      //bfs
      Queue<TreeNode> q = new ArrayDeque<>();
      q.offer(root);
      while(!q.isEmpty())
      {
        TreeNode node = q.poll();
        //
        TreeNode temp = node.left;
        node.left=node.right;
        node.right=temp;

        //swap krne se pehle children ko q me insert karo ya baad m farak nhi padega
        if(node.left!=null) q.offer(node.left);
        if(node.right!=null) q.offer(node.right);
      }
      return root;
      
    }
}