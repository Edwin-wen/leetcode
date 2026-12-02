// clang-format off
// ============================================================================
// 1120. 子树的最大平均值 - 方法一：递归
// 【算法思路】
// 设计后序遍历递归函数 dfs(root)，返回以 root 为根的子树的 (节点值之和 s, 节点个数 n)。
// 先递归获取左右子树的和与节点数，汇总得到当前子树的 s = root.val + ls + rs 与 n = 1 + ln + rn，用 s / n 更新全局最大平均值 ans，再将 (s, n) 返回给父节点。
// 【图示推演】
// 示例：root = [5, 6, 1]
//       5
//     ╱   ╲
//    6     1
// dfs(6) -> (6, 1), avg = 6.0 -> ans = 6.0
// dfs(1) -> (1, 1), avg = 1.0 -> ans = 6.0
// dfs(5) -> (5+6+1, 1+1+1) = (12, 3), avg = 4.0 -> ans = 6.0
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为二叉树节点数，每个节点仅访问一次。
// 空间复杂度：O(n)，最坏情况下递归栈深度为树高 n。
// ============================================================================
// clang-format on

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
    private double ans;

    public double maximumAverageSubtree(TreeNode root) {
        dfs(root);
        return ans;
    }

    private int[] dfs(TreeNode root) {
        if (root == null) {
            return new int[2];
        }
        // 递归获取左右子树的节点和与节点数
        var l = dfs(root.left);
        var r = dfs(root.right);
        // 汇总当前子树的和 s 与节点个数 n
        int s = root.val + l[0] + r[0];
        int n = 1 + l[1] + r[1];
        // 更新最大子树平均值
        ans = Math.max(ans, s * 1.0 / n);
        return new int[] {s, n};
    }
}