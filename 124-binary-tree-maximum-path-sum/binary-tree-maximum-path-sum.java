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
    int ans=Integer.MIN_VALUE;
    public int maxPathSum(TreeNode root) {
        if(root == null) return 0;
        ans=root.val;
        check(root);
        return ans;
    }
    int check(TreeNode root)
    {
        if(root==null) return 0;
        int ls=Math.max(0,check(root.left));
        int rs= Math.max(0,check(root.right));
        ans= Math.max(ans,ls+rs+root.val);
        return root.val+Math.max(ls,rs);
        
    }
}