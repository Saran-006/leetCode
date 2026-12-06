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

    public static List<List<Integer>> res;

    public static void bt(TreeNode n,int t,List<Integer> arr,int s){
        s+=n.val;
        arr.add(n.val);
        if (n.left==null && n.right ==null){
            if (s==t){
                res.add(new ArrayList(arr));
            }
            // return;
        }
        if (n.left!=null)
        bt(n.left,t,arr,s);

        if (n.right!=null)
        bt(n.right,t,arr,s);

        arr.remove(arr.size()-1);
    }

    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        res=new ArrayList<>();

        if (root!=null)
        bt(root,targetSum,new ArrayList<Integer>(),0);

        return res;
    }
}