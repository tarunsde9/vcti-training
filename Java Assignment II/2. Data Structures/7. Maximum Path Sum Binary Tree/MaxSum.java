public class MaxSum {

    public static int maxPathSum(TreeNode root, int[] ans) {
        if(root == null) return 0;

        int left = Math.max(0, maxPathSum(root.left, ans));
        int right = Math.max(0, maxPathSum(root.right, ans));
        ans[0] = Math.max(ans[0], root.val + left + right);
        return root.val + Math.max(left, right);
    }
}
