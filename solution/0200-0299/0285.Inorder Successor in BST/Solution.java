// clang-format off
// ============================================================================
// 285. 二叉搜索树中的中序后继 - 方法一：利用 BST 性质二分搜索
//
// 【算法思路】
// 二叉搜索树（BST）的中序遍历严格递增，因此节点 p 的中序后继等价于「树中节点值严格大于 p.val 的所有节点里值最小的那一个」。
// 从根节点 root 出发向下搜索并维护候选答案 ans = null：
// 1. 若当前节点 root.val > p.val，则 root 可能是后继，先更新 ans = root，再向左子树 root = root.left 寻找是否存在更小的合法节点；
// 2. 若 root.val <= p.val，则 root 及其左子树都不可能大于 p.val，直接向右子树 root = root.right 搜索。
//
// 【图示推演】
// 示例：root = [5, 3, 6, 2, 4, null, null, 1], p = 4
//        5
//       ╱ ╲
//      3   6
//     ╱ ╲
//    2   4
// 当前 root=5 (>4) -> ans=5, 左移至 3
// 当前 root=3 (<=4) -> 右移至 4
// 当前 root=4 (<=4) -> 右移至 null -> 循环结束，返回 ans=5
//
// 【复杂度分析】
// - 时间复杂度：O(h)，h 为二叉搜索树高度，最坏退化为 O(n)。
// - 空间复杂度：O(1)，迭代查找仅使用常数个指针变量。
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
    public TreeNode inorderSuccessor(TreeNode root, TreeNode p) {
        // ans 保存目前为止最优的中序后继候选
        TreeNode ans = null;
        while (root != null) {
            // root.val > p.val 时记录候选并向左探索更小节点
            if (root.val > p.val) {
                ans = root;
                root = root.left;
            } else {
                // root.val <= p.val 时向右子树缩小搜索范围
                root = root.right;
            }
        }
        return ans;
    }
}