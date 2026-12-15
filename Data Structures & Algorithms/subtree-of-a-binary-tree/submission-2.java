class Solution {
    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
        StringBuilder s1 = new StringBuilder();
        StringBuilder s2 = new StringBuilder();

        preorder(root, s1);
        preorder(subRoot, s2);

        return s1.toString().contains(s2.toString());
    }

    public void preorder(TreeNode node, StringBuilder s) {
        if (node == null) {
            s.append("#,");
            return;
        }

        s.append(node.val).append(",");

        preorder(node.left, s);
        preorder(node.right, s);
    }
}