// clang-format off
// ============================================================================
// 156. 上下翻转二叉树 - 方法一：递归
//
// 【题目描述】
// 给你一个二叉树的根节点 root ，请你将此二叉树上下翻转，并返回新的根节点。
//
// 你可以按下面的步骤翻转一棵二叉树：
//
// - 原来的左子节点变成新的根节点
//
// - 原来的根节点变成新的右子节点
//
// - 原来的右子节点变成新的左子节点
//
// [图示见题面]
//
// 上面的步骤逐层进行。题目数据保证每个右节点都有一个同级节点（即共享同一父节点的左节点）且不存在子节点。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [1,2,3,4,5]
// 输出：[4,5,2,null,null,3,1]
//
// 示例 2：
//
// 输入：root = []
// 输出：[]
//
// 示例 3：
//
// 输入：root = [1]
// 输出：[1]
//
// 提示：
//
// - 树中节点数目在范围 [0, 10] 内
//
// - 1 <= Node.val <= 10
//
// - 树中的每个右节点都有一个同级节点（即共享同一父节点的左节点）
//
// - 树中的每个右节点都没有子节点
//
// 【算法思路】
// 由题意知树的每个右节点均为叶子且必有左兄弟，因此整棵树呈「沿左链向下延伸、右挂叶子」的形态。
// 递归策略：
// 1. 递归基：若 root 为空或没有左子节点，root 本身即为最左叶子（翻转后的新根节点），直接返回；
// 2. 递归向下翻转 root->left，取得整棵树的新根 newRoot；
// 3. 回溯重接：令原左子节点 root->left 的右指针指向原根 root，左指针指向原右兄弟 root->right；
// 4. 清空原根 root 的左右指针以断开旧连接（防止形成环），返回 newRoot。
//
// 【图示推演】
// 以 root = [1, 2, 3, 4, 5] 为例：
// 原树:      1         翻转过程：
//           ╱ ╲        1) 递归至 4（无左子），newRoot = 4
//          2   3       2) 回到 2：2.left(4).right=2, 4.left=5, 清空 2 的左右 -> 4->(5,2)
//         ╱ ╲          3) 回到 1：1.left(2).right=1, 2.left=3, 清空 1 的左右 -> 2->(3,1)
//        4   5         最终结构：[4, 5, 2, null, null, 3, 1]
//
// 【复杂度分析】
// 时间复杂度：O(n)，沿左链每个节点访问一次。
// 空间复杂度：O(n)，递归栈深度等于树高（最坏为 n）。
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
    public TreeNode upsideDownBinaryTree(TreeNode root) {
        // 左子树为空时当前节点即为最左节点，也就是最终的新根
        if (root == null || root.left == null) {
            return root;
        }
        // 递归深入左链底部获取新根 newRoot
        TreeNode newRoot = upsideDownBinaryTree(root.left);
        // 回溯时调整左孩子指针：右接父节点 root，左接原右兄弟
        root.left.right = root;
        root.left.left = root.right;
        // 置空 root 的左右子节点，避免成为新右子树后仍带旧环
        root.left = null;
        root.right = null;
        return newRoot;
    }
}