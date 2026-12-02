// clang-format off
// ============================================================================
// 1145. 二叉树着色游戏 - 方法一：DFS
// 【算法思路】
// 一号玩家占据节点 x 后，整棵树被节点 x 分割为三个互不连通的区域：x 的左子树（大小 l）、x 的右子树（大小 r）以及 x 的父节点方向剩余部分（大小 n - l - r - 1）。
// 二号玩家最优策略是紧邻 x 选择这三个区域中节点数最大的一个区域的入口节点，从而独占整个区域；只要 max(l, r, n - l - r - 1) > n / 2，二号玩家必胜。
// 【图示推演】
// 示例：n = 11, x = 3（完全二叉树 1..11）
// 节点 3 的左子树 l = 1 (节点 6)，右子树 r = 1 (节点 7)
// 父方向连通块大小 = 11 - 1 - 1 - 1 = 8
// max(1, 1, 8) = 8 > 11/2 (5) -> 二号玩家选父节点 1 即可独占 8 个节点，返回 true
// 【复杂度分析】
// 时间复杂度：O(n)，DFS 查找 x 与统计子树节点数各遍历至多 n 个节点。
// 空间复杂度：O(n)，最坏情况下递归调用栈深度为 n。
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
    public boolean btreeGameWinningMove(TreeNode root, int n, int x) {
        // 定位值为 x 的节点
        TreeNode node = dfs(root, x);
        // 分别计算 x 的左、右子树大小
        int l = count(node.left);
        int r = count(node.right);
        // 检查三个连通块的最大节点数是否超过 n/2
        return Math.max(Math.max(l, r), n - l - r - 1) > n / 2;
    }

    private TreeNode dfs(TreeNode root, int x) {
        if (root == null || root.val == x) {
            return root;
        }
        TreeNode node = dfs(root.left, x);
        return node == null ? dfs(root.right, x) : node;
    }

    private int count(TreeNode root) {
        if (root == null) {
            return 0;
        }
        return 1 + count(root.left) + count(root.right);
    }
}