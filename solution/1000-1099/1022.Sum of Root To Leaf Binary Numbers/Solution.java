// clang-format off
// ============================================================================
// 1022. 从根到叶的二进制数之和 - 方法一：递归
//
// 【算法思路】
// 每条从根节点到叶节点的路径对应一个从高位到低位的二进制数。沿着树向下递归时，把父节点传下的路径前缀值 x 左移一位并或上当前节点值 root.val，即 x = (x << 1) | root.val。
// 若当前节点为空，说明不存在有效路径，返回 0。
// 若当前节点左右子树皆为空（即叶节点），直接返回累计好的二进制数 x；否则递归返回左右子树的路径和之和。
//
// 【图示推演】
// 以 root = [1, 0, 1, 0, 1, 0, 1] 为例：
//         1 (x=1)
//       ╱         ╲
//     0 (10=2)    1 (11=3)
//    ╱   ╲       ╱   ╲
//   0(4)  1(5)  0(6)  1(7)
// 叶子总和 = 4 + 5 + 6 + 7 = 22。
//
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为二叉树节点数，每个节点恰好访问一次。
// 空间复杂度：O(n)，最坏情况（链状树）递归调用栈深度为 n。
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
    public int sumRootToLeaf(TreeNode root) {
        return dfs(root, 0);
    }

    private int dfs(TreeNode root, int x) {
        // 递归边界：空节点返回 0
        if (root == null) {
            return 0;
        }
        // 将上层路径值左移一位后并入当前节点二进制位
        x = x << 1 | root.val;
        // 左右子树皆为 null 时说明到达叶子，返回路径和 x
        if (root.left == root.right) {
            return x;
        }
        // 累加左右子树传回的路径数值之和
        return dfs(root.left, x) + dfs(root.right, x);
    }
}
