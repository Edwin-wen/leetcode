// clang-format off
// ============================================================================
// 2331. 计算布尔二叉树的值 - 方法一：递归
// 【题目描述】
// 给你一棵 完整二叉树 的根，这棵树有以下特征：
//
// - 叶子节点 要么值为 0 要么值为 1 ，其中 0 表示 False ，1 表示 True 。
//
// - 非叶子节点 要么值为 2 要么值为 3 ，其中 2 表示逻辑或 OR ，3 表示逻辑与 AND 。
//
// 计算 一个节点的值方式如下：
//
// - 如果节点是个叶子节点，那么节点的 值 为它本身，即 True 或者 False 。
//
// - 否则，计算 两个孩子的节点值，然后将该节点的运算符对两个孩子值进行 运算 。
//
// 返回根节点 root 的布尔运算值。
//
// 完整二叉树 是每个节点有 0 个或者 2 个孩子的二叉树。
//
// 叶子节点 是没有孩子的节点。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [2,1,3,null,null,0,1]
// 输出：true
// 解释：上图展示了计算过程。
// AND 与运算节点的值为 False AND True = False 。
// OR 运算节点的值为 True OR False = True 。
// 根节点的值为 True ，所以我们返回 true 。
//
// 示例 2：
//
// 输入：root = [0]
// 输出：false
// 解释：根节点是叶子节点，且值为 false，所以我们返回 false 。
//
// 提示：
//
// - 树中节点数目在 [1, 1000] 之间。
//
// - 0 <= Node.val <= 3
//
// - 每个节点的孩子数为 0 或 2 。
//
// - 叶子节点的值为 0 或 1 。
//
// - 非叶子节点的值为 2 或 3 。
//
// 【算法思路】
// 题目给定的是完整二叉树，每个节点要么是叶子节点（左右子树均为空，值为 0 或 1），要么是拥有两个子节点的逻辑运算节点（2=OR，3=AND）。
// 递归求值：若 root.left 为空，直接返回 root.val == 1；否则根据 root.val 是 2 还是 3，对左右子树的递归结果执行逻辑或（||）或逻辑与（&&）。
// 【图示推演】
// root = [2(OR), 1(T), 3(AND), null, null, 0(F), 1(T)]
//   右子树 AND(0, 1) -> False && True = False
//   根节点 OR(1, False) -> True || False = True
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点最多访问一次（短路求值时可能更少）。
// 空间复杂度：O(h)，h 为树高，最坏 O(n) 为递归调用栈空间。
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
    public boolean evaluateTree(TreeNode root) {
        // 左子节点为空说明是叶子节点，返回其真值
        if (root.left == null) {
            return root.val == 1;
        }
        // 值为 2 时返回左右子树的逻辑或结果
        if (root.val == 2) {
            return evaluateTree(root.left) || evaluateTree(root.right);
        }
        // 值为 3 时返回左右子树的逻辑与结果
        return evaluateTree(root.left) && evaluateTree(root.right);
    }
}