// clang-format off
// ============================================================================
// 538. 把二叉搜索树转换为累加树 - 方法一：递归反中序遍历
//
// 【题目描述】
// 给出二叉 搜索 树的根节点 root，该树的节点值各不相同，请你将其转换为累加树（Greater Sum Tree），将其转换为一个更大的树，使得原始二叉搜索树中的每个节点值都变为原本值加上原本二叉搜索树中所有比该节点值大的节点值的总和。
//
// 提醒一下，二叉搜索树满足下列约束条件：
//
// - 节点的左子树仅包含键 小于 节点键的节点。
//
// - 节点的右子树仅包含键 大于 节点键的节点。
//
// - 左右子树也必须是二叉搜索树。
//
// 注意：本题和 1038: https://leetcode.cn/problems/binary-search-tree-to-greater-sum-tree/ 相同
//
// 示例 1：
//
// [图示见题面]
//
// 输入：[4,1,6,0,2,5,7,null,null,null,3,null,null,null,8]
// 输出：[30,36,21,36,35,26,15,null,null,null,33,null,null,null,8]
//
// 示例 2：
//
// 输入：root = [0,null,1]
// 输出：[1,null,1]
//
// 示例 3：
//
// 输入：root = [1,0,2]
// 输出：[3,3,2]
//
// 示例 4：
//
// 输入：root = [3,2,4,1]
// 输出：[7,9,4,10]
//
// 提示：
//
// - 树中的节点数介于 0 和 10^4^ 之间。
//
// - 每个节点的值介于 -10^4 和 10^4 之间。
//
// - 树中的所有值 互不相同 。
//
// - 给定的树为二叉搜索树。
//
// 【算法思路】
// 二叉搜索树 (BST) 的中序遍历（左-根-右）呈严格递增顺序，而反向中序遍历（右-根-左）则呈严格递减顺序。
// 每个节点的新值等于「原树中所有大于或等于该节点值的节点之和」，恰好就是在反中序遍历中截止到当前节点（含自身）的累加前缀和 s。
// 因此按「右子树 -> 当前节点 -> 左子树」递归遍历，到达当前节点时执行 s += root.val 并将 root.val 更新为 s 即可。
//
// 【图示推演】
// 示例：root = [1, 0, 2]，反中序访问次序：2 -> 1 -> 0
// 访问 2: s = 0 + 2 = 2 -> 节点 2 改为 2
// 访问 1: s = 2 + 1 = 3 -> 节点 1 改为 3
// 访问 0: s = 3 + 0 = 3 -> 节点 0 改为 3 -> 最终树 [3, 3, 2]
//
// 【复杂度分析】
// - 时间复杂度：O(n)，每个节点仅被访问和修改一次，n 为节点总数。
// - 空间复杂度：O(n)，递归栈深度在最坏链状树情况下为 O(n)。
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
    private int s;

    public TreeNode convertBST(TreeNode root) {
        dfs(root);
        return root;
    }

    private void dfs(TreeNode root) {
        if (root == null) {
            return;
        }
        // 按「右-根-左」顺序优先访问右子树
        dfs(root.right);
        // 更新全局累加和 s 并写回当前节点
        s += root.val;
        root.val = s;
        // 再访问左子树处理更小键值的节点
        dfs(root.left);
    }
}