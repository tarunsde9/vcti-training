class Main {
    public static void main(String[] args) {
        int[] ans = new int[1];
        ans[0] = Integer.MIN_VALUE;
        TreeNode root = new TreeNode(-10);

        root.left = new TreeNode(9);
        root.right = new TreeNode(20);

        root.right.left = new TreeNode(15);
        root.right.right = new TreeNode(7);

        MaxSum.maxPathSum(root, ans);
        System.out.println("The maximum path sum is : " + ans[0]);
    }
}
