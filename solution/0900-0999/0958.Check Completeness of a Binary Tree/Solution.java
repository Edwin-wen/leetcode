// clang-format off
// ============================================================================
// 958. 二叉树的完全性检验 - 方法一：层序遍历（BFS）
// 【题目描述】
// 给你一棵二叉树的根节点 root ，请你判断这棵树是否是一棵 完全二叉树 。
//
// 在一棵 完全二叉树 中，除了最后一层外，所有层都被完全填满，并且最后一层中的所有节点都尽可能靠左。最后一层（第 h 层）中可以包含 1 到 2^h 个节点。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [1,2,3,4,5,6]
// 输出：true
// 解释：最后一层前的每一层都是满的（即，节点值为 {1} 和 {2,3} 的两层），且最后一层中的所有节点（{4,5,6}）尽可能靠左。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：root = [1,2,3,4,5,null,7]
// 输出：false
// 解释：值为 7 的节点不满足条件「节点尽可能靠左」。
//
// 提示：
//
// - 树中节点数目在范围 [1, 100] 内
//
// - 1 <= Node.val <= 1000
//
// 【算法思路】
// 完全二叉树按层序遍历（包含空子节点）展开时，所有非空节点必然连续出现在前半段，一旦遇到第一个空节点，队列中剩余的所有元素都必须是空节点。
// 使用队列进行 BFS，不断弹出非空节点并将其左右孩子（无论是否为空）入队；当队首首次出现空节点时停止扩展，随后检查队列中剩余元素是否全为空。
// 【图示推演】
// 例：root = [1, 2, 3, 4, 5, null, 7]
// 层序出队：1 -> 2 -> 3 -> 4 -> 5 -> null（首次遇到空节点，停止扩展）
// 此时队列剩余：[7, null, null, null, null]，包含非空节点 7
// 因此不是完全二叉树，返回 false。
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点及其空孩子最多入队出队一次。空间复杂度：O(n)，为队列空间。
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
    public boolean isCompleteTree(TreeNode root) {
        Deque<TreeNode> q = new LinkedList<>();
        q.offer(root);
        // 在遇到第一个 null 前持续层序扩展左右孩子
        while (q.peek() != null) {
            TreeNode node = q.poll();
            q.offer(node.left);
            q.offer(node.right);
        }
        // 移除队首连续的所有 null
        while (!q.isEmpty() && q.peek() == null) {
            q.poll();
        }
        // 若剩余队列为空则满足完全二叉树定义
        return q.isEmpty();
    }
}