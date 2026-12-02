// clang-format off
// ============================================================================
// 776. 拆分二叉搜索树 - 方法一：递归
//
// 【算法思路】
// 递归函数返回长度为 2 的节点数组 [small, large]，分别代表拆分后「所有节点 <= target」的 BST 根和「所有节点 > target」的 BST 根。
// 若当前节点 root 为空，直接返回 [null, null]。
// 若 root.val <= target，则 root 及其整个左子树都属于 small，只需递归拆分 root.right 得到 [l, r]，令 root.right = l 接回较小部分，返回 [root, r]；反之若 root.val > target，则 root 及其整个右子树都属于 large，递归拆分 root.left 得到 [l, r]，令 root.left = r，返回 [l, root]。
//
// 【图示推演】
// 示例：root = [4, 2, 6, 1, 3, 5, 7], target = 2
// 1. 根 4 > 2 -> 拆分左子树 2：
//    2 <= 2 -> 拆分右子树 3：
//      3 > 2 -> 拆分 3 的左子树 null 得 [null, null]，3.left=null -> 返回 [null, 3]
//    2.right = null -> 返回 [2(左1), 3]
// 2. 4.left = 3 -> 最终返回 [2(左1), 4(左3, 右6(5,7))]
//
// 【复杂度分析】
// - 时间复杂度：O(h)，其中 h 为 BST 的高度，最坏退化为链时为 O(n)。
// - 空间复杂度：O(h)，递归调用栈深度等于树高 h，最坏 O(n)。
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
    private int t;

    public TreeNode[] splitBST(TreeNode root, int target) {
        t = target;
        return dfs(root);
    }

    private TreeNode[] dfs(TreeNode root) {
        // 空树基线条件：返回 [null, null]
        if (root == null) {
            return new TreeNode[] {null, null};
        }
        // 当前值 <= target 时归入第一棵树，右子树拆分出的 <= target 部分重新挂到 root.right
        if (root.val <= t) {
            TreeNode[] ans = dfs(root.right);
            root.right = ans[0];
            ans[0] = root;
            return ans;
        } else {
            // 当前值 > target 时归入第二棵树，左子树拆分出的 > target 部分重新挂到 root.left
            TreeNode[] ans = dfs(root.left);
            root.left = ans[1];
            ans[1] = root;
            return ans;
        }
    }
}