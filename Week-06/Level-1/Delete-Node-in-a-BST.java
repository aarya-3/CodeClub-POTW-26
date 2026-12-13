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
    public TreeNode deleteNode(TreeNode root, int key) {
        if(root == null) return null;
        TreeNode trav = root;
        TreeNode parent = null;

        while(trav != null && trav.val != key){
            parent = trav;
            if(trav.val > key){
                trav = trav.left;
            }

            else{
                trav = trav.right;
            }
        }

        if(trav == null) return root;

        if(trav.left == null && trav.right == null){
            if(trav == root){
                root = null;
            }

            else if(parent.left == trav){
                parent.left = null;
            }

            else{
                parent.right = null;
            }
        }

        else if(trav.left != null && trav.right == null){
            if(trav == root){
                root = root.left;
            }

            else if(parent.left == trav){
                parent.left = trav.left;
            }

            else{
                parent.right = trav.left;
            }
        }

        else if(trav.left == null && trav.right != null){
            if(trav == root){
                root = root.right;
            }

            else if(parent.left == trav){
                parent.left = trav.right;
            }

            else{
                parent.right = trav.right;
            }
        }

        else{
            TreeNode predecessor = trav.left;
            TreeNode preParent = trav;

            while(predecessor.right != null){
                preParent = predecessor;
                predecessor = predecessor.right;
            }

            trav.val = predecessor.val;

            if(preParent == trav){
                preParent.left = predecessor.left;
            }

            else{
                preParent.right = predecessor.left;
            }
        }

        return root;
    }
}
