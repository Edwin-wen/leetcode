// clang-format off
// ============================================================================
// 98. 验证二叉搜索树：中序遍历递归
//
// 【题目描述】
// 给你一个二叉树的根节点 root ，判断其是否是一个有效的二叉搜索树。
//
// 有效 二叉搜索树定义如下：
//
// - 节点的左子树只包含 严格小于 当前节点的数。
//
// - 节点的右子树只包含 严格大于 当前节点的数。
//
// - 所有左子树和右子树自身必须也是二叉搜索树。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [2,1,3]
// 输出：true
//
// 示例 2：
//
// [图示见题面]
//
// 输入：root = [5,1,4,null,null,3,6]
// 输出：false
// 解释：根节点的值是 5 ，但是右子节点的值是 4 。
//
// 提示：
//
// - 树中节点数目范围在[1, 10^4] 内
//
// - -2^31 <= Node.val <= 2^31 - 1
//
// 【算法思路】
// 有效二叉搜索树的中序遍历结果必然是严格单调递增序列，这比单独校验「左孩子 < 根 < 右孩子」更加充分且等价于全局子树值域约束。
// 在递归中序遍历过程中维护全局/闭包变量 prev 记录上一个访问到的节点（或节点值）：先递归检验左子树，若左子树非法直接返回 false；再判断当前节点值是否严格大于 prev，若满足 prev >= cur 则违反严格递增性质返回 false；最后更新 prev 并递归右子树。
//
// 【图示推演】
// 示例：root = [5, 1, 4, null, null, 3, 6]
// 中序遍历顺序：1 -> 5 -> 3 -> 4 -> 6
// 1) 访问 1: prev=null -> 更新 prev=1
// 2) 访问 5: 1 < 5 合法 -> 更新 prev=5
// 3) 访问 3: prev(5) >= 3，破坏严格递增性质！立即返回 false
//
// 【复杂度分析】
// 时间复杂度：O(n)，最坏遍历全部 n 个节点；空间复杂度：O(n)，取决于递归调用栈深度。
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
    private TreeNode prev;

    public boolean isValidBST(TreeNode root) {
        return dfs(root);
    }

    private boolean dfs(TreeNode root) {
        if (root == null) {
            return true;
        }
        // 左子树合法性校验未通过时立即剪枝返回
        if (!dfs(root.left)) {
            return false;
        }
        // 中序相邻元素需严格递增，相等或递减均非法
        if (prev != null && prev.val >= root.val) {
            return false;
        }
        // 更新 prev 为当前节点后继续验证右子树
        prev = root;
        return dfs(root.right);
    }
}