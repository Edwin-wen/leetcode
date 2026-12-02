// ============================================================================
// 993. 二叉树的堂兄弟节点 - 方法二：DFS
// 【算法思路】
// 设计递归函数 dfs(node, parent, depth)，在深度优先搜索过程中显式传递当前节点的父节点与深度。
// 当遇到值为 x 或 y 的节点时，分别保存对应的深度与父节点；整棵树遍历完毕后，检查两者是否满足深度相等且父节点不同。
// 【图示推演】
// 示例：root = [1, 2, 3, null, 4, null, 5], x = 5, y = 4
//   dfs(1, null, 0) -> dfs(2, 1, 1) -> dfs(4, 2, 2) 记录 y: (d2=2, p2=2)
//   回溯 -> dfs(3, 1, 1) -> dfs(5, 3, 2) 记录 x: (d1=2, p1=3)
//   比较：d1 == d2 且 p1 != p2 -> 返回 true
// 【复杂度分析】
// 时间复杂度：O(n)，遍历整棵二叉树所有节点。空间复杂度：O(h)，h 为树高（最坏 O(n)）。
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

function isCousins(root: TreeNode | null, x: number, y: number): boolean {
    let [d1, d2, p1, p2] = [0, 0, null, null];
    const dfs = (root: TreeNode | null, parent: TreeNode | null, depth: number) => {
        if (!root) {
            return;
        }
        // 找到目标节点 x 或 y 时保存其深度与父节点
        if (root.val === x) {
            [d1, p1] = [depth, parent];
        } else if (root.val === y) {
            [d2, p2] = [depth, parent];
        }
        // 递归遍历左右子树，传递当前节点为父节点
        dfs(root.left, root, depth + 1);
        dfs(root.right, root, depth + 1);
    };
    dfs(root, null, 0);
    // 判断两者是否深度相同且父节点不同
    return d1 === d2 && p1 !== p2;
}
