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
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        TreeNode node =root;

        if (p.val < node.val && q.val <node.val) {
            return lowestCommonAncestor(node.left, p, q);
        }
        if (p.val > node.val && q.val > node.val) {
            return lowestCommonAncestor(node.right,p,q);
        }
        return node;
        
    }
}
