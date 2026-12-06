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

    public static boolean f=false;

    public static void bt(TreeNode n,int t,int s){

        s+=n.val;
        // System.out.println(s);
        
        if (f || (n.left==null && n.right==null)){
            if(s==t){f=true;}
            return;
        }
        if (n.left!=null)
        bt(n.left,t,s);

        if (n.right!=null)
        bt(n.right,t,s);

    }

    public boolean hasPathSum(TreeNode root, int targetSum) {

        f=false;

        if (root!=null)
        bt(root,targetSum,0);

        return f;
    }
}