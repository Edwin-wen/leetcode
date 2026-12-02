// ============================================================================
// 572. 另一棵树的子树 - 方法一：DFS 递归匹配
//
// 【算法思路】
// 设计辅助函数 same(p, q) 判断两棵二叉树结构和节点值是否完全相同。
// 在主函数 isSubtree 中遍历 root 的每个节点，只要以当前节点为根的子树与 subRoot 相同，或其左、右子树包含 subRoot 即返回 true。
//
// 【图示推演】
//       3               4
//      ╱ ╲             ╱ ╲
//     4   5    与     1   2   -> 在 root=3 处 same(3,4)=false
//    ╱ ╲                       递归左子树 root=4 -> same(4,4)=true 返回 true
//   1   2
//
// 【复杂度分析】
// 时间复杂度 O(n * m)，空间复杂度 O(max(n, m))（递归栈空间），其中 n、m 分别为两棵树的节点数。
// ============================================================================

/**
 * Definition for a binary tree node.
 * function TreeNode(val, left, right) {
 *     this.val = (val===undefined ? 0 : val)
 *     this.left = (left===undefined ? null : left)
 *     this.right = (right===undefined ? null : right)
 * }
 */
/**
 * @param {TreeNode} root
 * @param {TreeNode} subRoot
 * @return {boolean}
 */
var isSubtree = function (root, subRoot) {
    const same = (p, q) => {
        // 任一节点为空时，只有同时为空才返回 true
        if (!p || !q) {
            return p === q;
        }
        // 递归检验当前节点值以及左右子树是否完全一致
        return p.val === q.val && same(p.left, q.left) && same(p.right, q.right);
    };
    if (!root) {
        return false;
    }
    // 当前根匹配成功或左右子树中存在相同子树时返回 true
    return same(root, subRoot) || isSubtree(root.left, subRoot) || isSubtree(root.right, subRoot);
};
