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
 * class TreeNode {
 *     val: number
 *     left: TreeNode | null
 *     right: TreeNode | null
 *     constructor(val?: number, left?: TreeNode | null, right?: TreeNode | null) {
 *         this.val = (val===undefined ? 0 : val)
 *         this.left = (left===undefined ? null : left)
 *         this.right = (right===undefined ? null : right)
 *     }
 * }
 */
function isSubtree(root: TreeNode | null, subRoot: TreeNode | null): boolean {
    const same = (p: TreeNode | null, q: TreeNode | null): boolean => {
        // 处理空指针边界：同为空则相等，一空一非空则不等
        if (!p || !q) {
            return p === q;
        }
        // 自顶向下比较两树结构与节点值
        return p.val === q.val && same(p.left, q.left) && same(p.right, q.right);
    };
    if (!root) {
        return false;
    }
    // 判断当前节点为根或左、右子树是否包含 subRoot
    return same(root, subRoot) || isSubtree(root.left, subRoot) || isSubtree(root.right, subRoot);
}
