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
    public List<Integer> postorderTraversal(TreeNode root) {
        List<Integer>answer = new ArrayList<Integer>();
        Stack<TreeNode>stacktr = new Stack<TreeNode>();
        TreeNode node1 = root;
        if(node1==null){
                return answer;
            }
        stacktr.push(node1);
        while(!stacktr.isEmpty()){
            TreeNode node = stacktr.pop();
            answer.addFirst(node.val);
            if(node.left!=null){
                stacktr.push(node.left);
            }
            if(node.right!=null){
                stacktr.push(node.right);
            }
    
        }
        return answer;
    }
}