class Solution {
    public void helper(TreeNode root, List<Integer> ans) {
        if (root == null) return;

        if (root.left == null && root.right == null) {
            ans.add(root.val);
            return;
        }

        helper(root.left, ans);
        helper(root.right, ans);
    }

    public boolean leafSimilar(TreeNode root1, TreeNode root2) {
        List<Integer> tree1 = new ArrayList<>();
        List<Integer> tree2 = new ArrayList<>();

        helper(root1, tree1);
        helper(root2, tree2);

        return tree1.equals(tree2);
    }
}