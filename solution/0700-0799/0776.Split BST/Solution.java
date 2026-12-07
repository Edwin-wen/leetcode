// clang-format off
// ============================================================================
// 776. 拆分二叉搜索树 - 方法一：递归
//
// 【题目描述】
// 给你一棵二叉搜索树（BST）的根结点 root 和一个整数 target 。请将该树按要求拆分为两个子树：其中第一个子树结点的值都必须小于等于给定的目标值；另一个子树结点的值都必须大于目标值；树中并非一定要存在值为 target 的结点。
//
// 除此之外，树中大部分结构都需要保留，也就是说原始树中父节点 p 的任意子节点 c ，假如拆分后它们仍在同一个子树中，那么结点 p 应仍为 c 的父结点。
//
// 按顺序返回 两个子树的根结点的数组 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [4,2,6,1,3,5,7], target = 2
// 输出：[[2,1],[4,3,6,null,null,5,7]]
//
// 示例 2:
//
// 输入: root = [1], target = 1
// 输出: [[1],[]]
//
// 提示：
//
// - 二叉搜索树节点个数在 [1, 50] 范围内
//
// - 0 <= Node.val, target <= 1000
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