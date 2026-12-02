// ============================================================================
// 222. 完全二叉树的节点个数 - 方法一：递归
//
// 【算法思路】
// 不区分满二叉树与普通分支，直接利用二叉树递归定义：空树节点数为 0，非空树节点数为根节点本身 1 加上左、右子树的节点总数。
// 通过后序位置汇总左右子树返回值，对整棵树进行一次完整遍历即可得到总结点数。
//
// 【图示推演】
// 以完全二叉树 [1, 2, 3, 4, 5, 6] 为例：
//         1
//        ╱ ╲
//       2   3
//      ╱ ╲ ╱
//     4  5 6
//   count(2) = 1 + count(4) + count(5) = 1 + 1 + 1 = 3
//   count(3) = 1 + count(6) + count(null) = 1 + 1 + 0 = 2
//   count(1) = 1 + 3 + 2 = 6
//
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为二叉树节点个数，每个节点恰好访问一次。
// 空间复杂度：O(log n)（最坏递归栈深为完全二叉树高度 ⌈log2(n+1)⌉，一般二叉树为 O(n)）。
// ============================================================================

/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     public int val;
 *     public TreeNode left;
 *     public TreeNode right;
 *     public TreeNode(int val=0, TreeNode left=null, TreeNode right=null) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
public class Solution {
    public int CountNodes(TreeNode root) {
        // 空树不含任何节点，直接返回 0
        if (root == null) {
            return 0;
        }
        // 返回当前根节点 1 加上左右子树递归统计结果
        return 1 + CountNodes(root.left) + CountNodes(root.right);
    // 汇总整棵完全二叉树的节点总数
    }
}
