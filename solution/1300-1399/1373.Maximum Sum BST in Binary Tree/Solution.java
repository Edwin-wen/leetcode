// clang-format off
// ============================================================================
// 1373. 二叉搜索子树的最大键值和 - 方法一：DFS
// 【算法思路】
// 后序遍历返回四元组 (isBST, minVal, maxVal, sum)，分别表示当前子树是否为 BST、最小值、最大值及节点键值和；空树返回 (1, +inf, -inf, 0)。
// 若左右子树均为 BST 且 lmax < root.val < rmin，则当前子树是合法 BST，累加键值和并更新全局最大答案，否则返回非 BST 标记。
// 【图示推演】
// 子树 [3, 2, 5, null, null, 4, 6]:
// 左(2): (1,2,2,2); 右(5->4,6): (1,4,6,15)
// 根(3): 2 < 3 < 4 成立 -> 合法 BST，和 = 2+15+3 = 20，更新 ans = 20
// 【复杂度分析】
// 时间复杂度：O(n)，空间复杂度：O(h)，其中 n 为节点数，h 为树高。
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
    private final int inf = 1 << 30;

    public int maxSumBST(TreeNode root) {
        dfs(root);
        return ans;
    }

    private int[] dfs(TreeNode root) {
        if (root == null) {
            // 空子树视为合法 BST，返回哨兵最值与和 0
            return new int[] {1, inf, -inf, 0};
        }
        var l = dfs(root.left);
        var r = dfs(root.right);
        int v = root.val;
        // 验证当前子树是否满足二叉搜索树性质
        if (l[0] == 1 && r[0] == 1 && l[2] < v && r[1] > v) {
            int s = v + l[3] + r[3];
            // 用当前合法 BST 的键值和更新全局答案
            ans = Math.max(ans, s);
            return new int[] {1, Math.min(l[1], v), Math.max(r[2], v), s};
        }
        return new int[4];
    }
}