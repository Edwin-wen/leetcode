// clang-format off
// ============================================================================
// 1026. 节点与其祖先之间的最大差值 - 方法一：DFS
//
// 【算法思路】
// 对于任意节点，其与所有祖先节点的最大绝对差值，必然在它与祖先路径上的最小值 mi 或最大值 mx 之间取得。
// 自顶向下进行深度优先搜索，携带当前路径上的 mi 和 mx，每访问一个节点先更新全局最大差值 ans，再将当前节点值纳入 [mi, mx] 后递归左右子树。
//
// 【图示推演】
// 示例路径：8 -> 3 -> 1
// 访问 8: mi=8, mx=8, ans=0
// 访问 3: diff=max(|8-3|,|8-3|)=5 -> ans=5, 更新 mi=3, mx=8
// 访问 1: diff=max(|3-1|,|8-1|)=7 -> ans=7, 更新 mi=1, mx=8
//
// 【复杂度分析】
// - 时间复杂度：O(n)，其中 n 为二叉树节点数，每个节点恰好访问一次。
// - 空间复杂度：O(n)，最坏情况下树退化为链表，递归栈深度为 O(n)。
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
    private int ans;

    public int maxAncestorDiff(TreeNode root) {
        dfs(root, root.val, root.val);
        return ans;
    }

    private void dfs(TreeNode root, int mi, int mx) {
        if (root == null) {
            return;
        }
        // 计算当前节点与祖先最小值、最大值的最大绝对差
        int x = Math.max(Math.abs(mi - root.val), Math.abs(mx - root.val));
        ans = Math.max(ans, x);
        // 更新当前路径的最小值和最大值供子树使用
        mi = Math.min(mi, root.val);
        mx = Math.max(mx, root.val);
        // 携带更新后的路径最值递归遍历左右子树
        dfs(root.left, mi, mx);
        dfs(root.right, mi, mx);
    }
}