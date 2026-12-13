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
    public List<Integer> getAllElements(TreeNode root1, TreeNode root2) {
        List<Integer> list1 = new ArrayList<>();
        List<Integer> list2 = new ArrayList<>();
        List<Integer> ans = new ArrayList<>();

        inorder(root1, list1);
        inorder(root2, list2);
        
        int pt1 = 0, pt2 = 0;
        while(pt1 != list1.size() && pt2 != list2.size()){
            if(list1.get(pt1) <= list2.get(pt2)){
                ans.add(list1.get(pt1));
                pt1++;
            }

            else{
                ans.add(list2.get(pt2));
                pt2++;
            }
        }

        while(pt1 != list1.size()){
            ans.add(list1.get(pt1));
            pt1++;
        }

        while(pt2 != list2.size()){
            ans.add(list2.get(pt2));
            pt2++;
        }        

        return ans;
    }

    void inorder(TreeNode root, List<Integer> list){
        if(root != null){
            inorder(root.left, list);
            list.add(root.val);
            inorder(root.right, list);
        }
    }
}
