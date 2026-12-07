// clang-format off
// ============================================================================
// 111. 二叉树的最小深度 - 方法一：递归（分类讨论单侧空子树）
//
// 【题目描述】
// 给定一个二叉树，找出其最小深度。
//
// 最小深度是从根节点到最近叶子节点的最短路径上的节点数量。
//
// 说明：叶子节点是指没有子节点的节点。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [3,9,20,null,null,15,7]
// 输出：2
//
// 示例 2：
//
// 输入：root = [2,null,3,null,4,null,5,null,6]
// 输出：5
//
// 提示：
//
// - 树中节点数的范围在 [0, 10^5] 内
//
// - -1000
//
// 【算法思路】
// 最小深度定义为根节点到最近叶子节点（左右孩子均为空的节点）路径上的节点数。
// 需要特别注意单侧孩子为空的节点不是叶子节点，不能直接对空子树取 min 得到 0：
// 1. 若当前节点 root 为空，返回 0；
// 2. 若左子树为空，必须沿着右子树继续向下找叶子，返回 1 + minDepth(root.right)；
// 3. 若右子树为空，必须沿着左子树继续向下找叶子，返回 1 + minDepth(root.left)；
// 4. 若左右子树均非空，则返回 1 + min(minDepth(root.left), minDepth(root.right))。
//
// 【图示推演】
// 以退化链 root = [2, null, 3, null, 4] 为例：
//   2        <- left 为空，不能取 min(0, 2)，必须走 right -> 1 + 2 = 3
//    ╲
//     3      <- left 为空，必须走 right -> 1 + 1 = 2
//      ╲
//       4    <- 左右均空，是叶子节点 -> 返回 1
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点最多访问一次；空间复杂度：O(n)，最坏链状树时递归栈深度为 O(n)。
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
    public int minDepth(TreeNode root) {
        // 空树返回深度 0
        if (root == null) {
            return 0;
        }
        // 左为空时强制走右分支，防止误把非叶子当叶子
        if (root.left == null) {
            return 1 + minDepth(root.right);
        }
        // 右为空时强制走左分支
        if (root.right == null) {
            return 1 + minDepth(root.left);
        }
        // 双侧均非空时取左右最小深度的较小值加 1
        return 1 + Math.min(minDepth(root.left), minDepth(root.right));
    }
}