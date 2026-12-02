// clang-format off
// ============================================================================
// 1379. 找出克隆二叉树中的相同节点 - 方法一：DFS
// 【算法思路】
// 两棵二叉树结构完全相同，且进阶场景可能存在值相同的节点，因此不能仅靠节点值比较，而应比较节点引用（指针）。
// 设计同步递归函数 dfs(root1, root2)，同时遍历原树 original 与克隆树 cloned 的对应位置。
// 当 root1 == target 时直接返回对应的 root2；否则优先递归左子树，若左子树未找到再递归右子树。
// 【图示推演】
// original:   7             cloned:   7*
//           ╱   ╲                   ╱   ╲
//          4    [3]                4*   [3*]
// dfs(7, 7*) -> 7 != target -> 查左 dfs(4, 4*) 返回 null
//            -> 查右 dfs(3, 3*) -> 3 == target -> 返回 3*
// 【复杂度分析】
// 时间复杂度：O(n)，最坏情况下遍历树中所有 n 个节点。
// 空间复杂度：O(n)，递归调用栈的深度最坏为树的高度 O(n)。
// ============================================================================
// clang-format on

/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */

class Solution {
    private TreeNode target;

    public final TreeNode getTargetCopy(
        final TreeNode original, final TreeNode cloned, final TreeNode target) {
        this.target = target;
        return dfs(original, cloned);
    }

    private TreeNode dfs(TreeNode root1, TreeNode root2) {
        // 原树当前节点为空时返回 null
        if (root1 == null) {
            return null;
        }
        // 命中目标节点引用，返回克隆树对应节点
        if (root1 == target) {
            return root2;
        }
        TreeNode res = dfs(root1.left, root2.left);
        // 左子树未找到目标时，继续同步搜索右子树
        return res == null ? dfs(root1.right, root2.right) : res;
    }
}