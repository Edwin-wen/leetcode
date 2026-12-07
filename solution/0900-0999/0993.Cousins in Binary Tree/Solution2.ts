// ============================================================================
// 993. 二叉树的堂兄弟节点 - 方法二：DFS
// 【题目描述】
// 在二叉树中，根节点位于深度 0 处，每个深度为 k 的节点的子节点位于深度 k+1 处。
//
// 如果二叉树的两个节点深度相同，但 父节点不同 ，则它们是一对堂兄弟节点。
//
// 我们给出了具有唯一值的二叉树的根节点 root ，以及树中两个不同节点的值 x 和 y 。
//
// 只有与值 x 和 y 对应的节点是堂兄弟节点时，才返回 true 。否则，返回 false。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [1,2,3,4], x = 4, y = 3
// 输出：false
//
// 示例 2：
//
// [图示见题面]
//
// 输入：root = [1,2,3,null,4,null,5], x = 5, y = 4
// 输出：true
//
// 示例 3：
//
// [图示见题面]
//
// 输入：root = [1,2,3,null,4], x = 2, y = 3
// 输出：false
//
// 提示：
//
// - 二叉树的节点数介于 2 到 100 之间。
//
// - 每个节点的值都是唯一的、范围为 1 到 100 的整数。
//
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
