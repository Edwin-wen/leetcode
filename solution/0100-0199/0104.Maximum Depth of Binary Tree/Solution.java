// clang-format off
// ============================================================================
// 104. 二叉树的最大深度 - 方法一：递归（自底向上深度计算）
//
// 【题目描述】
// 给定一个二叉树 root ，返回其最大深度。
//
// 二叉树的 最大深度 是指从根节点到最远叶子节点的最长路径上的节点数。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [3,9,20,null,null,15,7]
// 输出：3
//
// 示例 2：
//
// 输入：root = [1,null,2]
// 输出：2
//
// 提示：
//
// - 树中节点的数量在 [0, 10^4] 区间内。
//
// - -100 <= Node.val <= 100
//
// 【算法思路】
// 二叉树的最大深度等于根节点到最远叶子节点路径上的节点数，具有天然的递归结构：
// 1. 基准情况：若当前节点 root 为空，其深度为 0；
// 2. 递归分解：分别递归求取左子树最大深度 l 和右子树最大深度 r；
// 3. 合并结果：当前树的最大深度为 max(l, r) + 1（加上当前根节点本身）。
//
// 【图示推演】
// 以 root = [3, 9, 20, null, null, 15, 7] 为例：
//         3          <- 1 + max(1, 2) = 3
//        ╱ ╲
//       9   20       <- 9 深度为 1；20 深度为 1 + max(1, 1) = 2
//          ╱  ╲
//         15   7     <- 叶子节点深度均为 1 + max(0, 0) = 1
// 自底向上汇总后，根节点返回最大深度 3。
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点仅被遍历一次；空间复杂度：O(h)，h 为二叉树高度（递归调用栈开销，最坏 O(n)）。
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
    public int maxDepth(TreeNode root) {
        // 空子树最大深度定义为 0
        if (root == null) {
            return 0;
        }
        // 递归获取左、右子树各自的最大深度
        int l = maxDepth(root.left);
        int r = maxDepth(root.right);
        // 返回左右子树深度的最大值加 1
        return 1 + Math.max(l, r);
    }
}