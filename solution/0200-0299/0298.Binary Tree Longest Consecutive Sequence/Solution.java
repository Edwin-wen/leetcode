// clang-format off
// ============================================================================
// 298. 二叉树最长连续序列 - 方法一：自底向上后序 DFS
//
// 【算法思路】
// 题目要求的连续序列必须沿着「父 -> 子」方向逐层递增 1。
// 定义递归函数 dfs(root) 返回「以节点 root 为起点向下延伸的最长连续序列长度」。
// 先递归获取左、右子树各自的起始长度，默认接上当前节点加 1 得 l 和 r；随后检查：若左孩子非空但 left.val - root.val != 1，说明无法从左孩子延续，将 l 重置为 1；同理对右孩子检查并重置 r。
// 取 t = max(l, r) 更新全局最大值 ans，并将 t 返回给父节点。
//
// 【图示推演】
// 示例：root = [1, null, 3, 2, 4, null, null, null, 5]
//      1
//       ╲
//        3
//       ╱ ╲
//      2   4
//           ╲
//            5
// dfs(5) = 1 -> dfs(4): 5-4==1 -> r=2, ans=2
// dfs(2) = 1 -> dfs(3): 2-3!=1(l=1), 4-3==1(r=3) -> t=3, ans=3
// dfs(1): 3-1!=1 -> r=1 -> 最终 ans = 3
//
// 【复杂度分析】
// - 时间复杂度：O(n)，每个节点仅在 DFS 中访问一次，n 为二叉树节点数。
// - 空间复杂度：O(n)，递归栈空间取决于树高，最坏链状树为 O(n)。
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

    public int longestConsecutive(TreeNode root) {
        dfs(root);
        return ans;
    }

    private int dfs(TreeNode root) {
        if (root == null) {
            return 0;
        }
        // 先求出从左右子节点出发的最长连续长度并加 1
        int l = dfs(root.left) + 1;
        int r = dfs(root.right) + 1;
        // 若左右孩子不能与父节点构成公差 1 的递增序列，重置长度为 1
        if (root.left != null && root.left.val - root.val != 1) {
            l = 1;
        }
        if (root.right != null && root.right.val - root.val != 1) {
            r = 1;
        }
        // 用当前节点开头的最优长度更新全局最大值
        int t = Math.max(l, r);
        ans = Math.max(ans, t);
        return t;
    }
}