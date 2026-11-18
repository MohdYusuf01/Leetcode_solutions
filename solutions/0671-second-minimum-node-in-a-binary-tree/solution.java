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
    public int findSecondMinimumValue(TreeNode root) {

        long ans = findMin(root, root.val);

        return ans == Long.MAX_VALUE ? -1 : (int) ans;
    }

    private long findMin(TreeNode root, int min) {

        if (root == null) {
            return Long.MAX_VALUE;
        }

        if (root.val > min) {
            return root.val;
        }

        long left = findMin(root.left, min);
        long right = findMin(root.right, min);

        return Math.min(left, right);
    }
}

