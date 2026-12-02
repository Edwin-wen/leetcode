// clang-format off
// ============================================================================
// 100. 相同的树 - 方法一：DFS
//
// 【算法思路】
// 两棵二叉树相同，当且仅当它们的根节点相同，且各自的左子树相同、右子树也相同。
// 递归基线：若 p 和 q 同为空（p == q）则返回 true；若仅一方为空或节点值不等（p.val != q.val）则返回 false；否则递归检验左右子树 isSameTree(p.left, q.left) && isSameTree(p.right, q.right)。
//
// 【图示推演】
// 示例：p = [1, 2, 1], q = [1, 1, 2]
//      1           1
//     ╱ ╲         ╱ ╲
//    2   1       1   2
// 1) 比较根：p(1) == q(1)，继续比较左子树
// 2) 比较左子：p.left(2) != q.left(1) -> 返回 false，短路终止
//
// 【复杂度分析】
// 时间复杂度：O(min(m, n))，至多访问两树中较小节点数；空间复杂度：O(min(m, n))，递归栈深度。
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
    public boolean isSameTree(TreeNode p, TreeNode q) {
        // 两者同为 null 或引用同一对象时相同
        if (p == q) return true;
        // 仅有其一为 null 或值不等则不同
        if (p == null || q == null || p.val != q.val) return false;
        // 左右子树须同时满足相同条件
        return isSameTree(p.left, q.left) && isSameTree(p.right, q.right);
    }
}