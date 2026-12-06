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
    
    public static int r=0;

    public static void dfs(TreeNode n,int t,Long s,HashMap<Long,Integer> ps){

        s+=n.val;
        if (ps.containsKey(s)){
            ps.put((long)s,ps.get(s)+1);
        }
        else{
            ps.put((long)s,1);
        }

        if(ps.containsKey(s-t)){
            int x=(t==0)?1:0;
            r+=ps.get(s-t)-x;
        }


        if(n.left!=null)
        dfs(n.left,t,s,ps);
        
        if(n.right!=null)
        dfs(n.right,t,s,ps);

        ps.put((long)s,ps.get(s)-1);

        if(ps.get(s)==0)
        ps.remove(s);
    }

    public int pathSum(TreeNode root, int targetSum) {
        
        r=0;


        HashMap <Long,Integer> ps=new HashMap<>();
        ps.put((long)0,1);
        if (root!=null)
            dfs(root,targetSum,(long)0,ps);

        return r;
    }
}