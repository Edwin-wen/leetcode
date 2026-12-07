// clang-format off
// ============================================================================
// 965. 单值二叉树 - 方法一：深度优先搜索（DFS）
// 【题目描述】
// 如果二叉树每个节点都具有相同的值，那么该二叉树就是单值二叉树。
//
// 只有给定的树是单值二叉树时，才返回 true；否则返回 false。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：[1,1,1,1,1,null,1]
// 输出：true
//
// 示例 2：
//
// [图示见题面]
//
// 输入：[2,2,2,5,2]
// 输出：false
//
// 提示：
//
// - 给定树的节点数范围是 [1, 100]。
//
// - 每个节点的值都是整数，范围为 [0, 99] 。
//
// 【算法思路】
// 单值二叉树要求所有节点的值都与根节点值 x 相同。
// 先记录根节点的值 x = root.val，再通过 DFS 遍历整棵树：若当前节点为空则返回 true；否则检查当前节点值是否等于 x，并递归检验左右子树是否均为单值二叉树。
// 【图示推演】
// 例：root = [2, 2, 2, 5, 2]，记录 x = 2
// 访问根 2 == 2 -> 左子 2 == 2 -> 左孙 5 != 2（返回 false）
// 逻辑与短路向上返回 false。
// 【复杂度分析】
// 时间复杂度：O(n)，最多访问每个节点一次。空间复杂度：O(h)，h 为二叉树高度（递归栈空间）。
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
    private int x;

    public boolean isUnivalTree(TreeNode root) {
        // 保存根节点值作为统一比较基准
        x = root.val;
        return dfs(root);
    }

    private boolean dfs(TreeNode root) {
        // 空节点返回 true
        if (root == null) {
            return true;
        }
        // 判断当前节点及左右子树是否全部等于 x
        return root.val == x && dfs(root.left) && dfs(root.right);
    }
}
