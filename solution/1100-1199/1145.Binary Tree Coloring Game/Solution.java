// clang-format off
// ============================================================================
// 1145. 二叉树着色游戏 - 方法一：DFS
// 【题目描述】
// 有两位极客玩家参与了一场「二叉树着色」的游戏。游戏中，给出二叉树的根节点 root，树上总共有 n 个节点，且 n 为奇数，其中每个节点上的值从 1 到 n 各不相同。
//
// 最开始时：
//
// - 「一号」玩家从 [1, n] 中取一个值 x（1 <= x <= n）；
//
// - 「二号」玩家也从 [1, n] 中取一个值 y（1 <= y <= n）且 y != x。
//
// 「一号」玩家给值为 x 的节点染上红色，而「二号」玩家给值为 y 的节点染上蓝色。
//
// 之后两位玩家轮流进行操作，「一号」玩家先手。每一回合，玩家选择一个被他染过色的节点，将所选节点一个 未着色 的邻节点（即左右子节点、或父节点）进行染色（「一号」玩家染红色，「二号」玩家染蓝色）。
//
// 如果（且仅在此种情况下）当前玩家无法找到这样的节点来染色时，其回合就会被跳过。
//
// 若两个玩家都没有可以染色的节点时，游戏结束。着色节点最多的那位玩家获得胜利 ✌️。
//
// 现在，假设你是「二号」玩家，根据所给出的输入，假如存在一个 y 值可以确保你赢得这场游戏，则返回 true ；若无法获胜，就请返回 false 。
//
// 示例 1 ：
//
// [图示见题面]
//
// 输入：root = [1,2,3,4,5,6,7,8,9,10,11], n = 11, x = 3
// 输出：true
// 解释：第二个玩家可以选择值为 2 的节点。
//
// 示例 2 ：
//
// 输入：root = [1,2,3], n = 3, x = 1
// 输出：false
//
// 提示：
//
// - 树中节点数目为 n
//
// - 1 <= x <= n <= 100
//
// - n 是奇数
//
// - 1 <= Node.val <= n
//
// - 树中所有值 互不相同
//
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