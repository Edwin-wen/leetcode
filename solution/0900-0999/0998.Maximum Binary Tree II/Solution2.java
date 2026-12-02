// clang-format off
// ============================================================================
// 998. 最大二叉树 II - 方法二：迭代
// 【算法思路】
// 若 val 大于根节点值，直接构造新根并将原 root 接为其左子树；否则沿着右链不断向下移动指针 curr，直到 curr.right 为空或 curr.right.val < val。
// 此时将原 curr.right 挂到新节点 node 的左子树位置（因为它在数组中位于 val 左侧），再令 curr.right = node 即可完成插入。
// 【图示推演】
// 示例：root = [5, 2, 3, null, 1], val = 4
//   root=5 > 4，curr=5，其右孩子 3 < 4，停止循环
//   令 node(4).left = 3，再令 5.right = node(4)
//   最终右链变为 5 -> 4(left: 3)
// 【复杂度分析】
// 时间复杂度：O(h)，h 为右链长度（最坏 O(n)）。空间复杂度：O(1)。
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
    public TreeNode insertIntoMaxTree(TreeNode root, int val) {
        // val 大于根值时直接构造新根返回
        if (root.val < val) {
            return new TreeNode(val, root, null);
        }
        TreeNode curr = root;
        TreeNode node = new TreeNode(val);
        // 沿右链找到第一个右子节点小于 val 的位置
        while (curr.right != null && curr.right.val > val) {
            curr = curr.right;
        }
        // 将旧右子树接到新节点左侧并更新 curr.right
        node.left = curr.right;
        curr.right = node;
        return root;
    }
}