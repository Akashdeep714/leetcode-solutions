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
    public String findDuplicateSubtreesHelper(TreeNode node, Map<String,Integer> map,
    List<TreeNode> res){
        if(node == null){
            return "";
        }

        // (()4())2()
        String key = "(" + findDuplicateSubtreesHelper(node.left, map, res) + ")" 
        + node.val + "(" + findDuplicateSubtreesHelper(node.right, map, res) + ")";

        map.put(key, map.getOrDefault(key, 0) + 1);

        if(map.get(key) == 2){
            res.add(node);
        }

        return key;
    }
    
    public List<TreeNode> findDuplicateSubtrees(TreeNode root) {
        // approach 1
        // initialisation : map(key -> count)
        // count == 2 ? res.add
        List<TreeNode> res = new ArrayList<>();

        Map<String,Integer> map = new HashMap<>();

        findDuplicateSubtreesHelper(root, map, res);

        return res;
    }
}