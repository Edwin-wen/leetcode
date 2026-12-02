// clang-format off
// ============================================================================
// 144. 二叉树的前序遍历 - 方法一：递归遍历
//
// 【算法思路】
// 前序遍历的访问顺序为「根节点 -> 左子树 -> 右子树」。
// 利用递归定义：遇空节点直接返回；否则先将当前节点值加入结果列表，再依次递归遍历左、右子树。
//
// 【图示推演】
// 以 root = [1, null, 2, 3] 为例：
//     1
//      ╲
//       2
//      ╱
//     3
// dfs(1): 记录 1 -> dfs(null) 返回 -> dfs(2)
// dfs(2): 记录 2 -> dfs(3) -> dfs(null) 返回
// dfs(3): 记录 3 -> 左右均为空返回  => ans = [1, 2, 3]
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点恰好被访问一次。
// 空间复杂度：O(n)，递归调用栈深度最坏为树高 n（链状树）。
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
    private List<Integer> ans = new ArrayList<>();

    public List<Integer> preorderTraversal(TreeNode root) {
        dfs(root);
        return ans;
    }

    private void dfs(TreeNode root) {
        // 到达空树时直接返回
        if (root == null) {
            return;
        }
        // 前序遍历先访问当前节点并记录值
        ans.add(root.val);
        // 递归访问左子树，再访问右子树
        dfs(root.left);
        dfs(root.right);
    }
}