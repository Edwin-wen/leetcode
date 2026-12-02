// ============================================================================
// 993. 二叉树的堂兄弟节点 - 方法一：BFS
// 【算法思路】
// 堂兄弟节点要求深度相同且父节点不同。利用队列进行层序遍历，队列中同时保存 (当前节点, 父节点) 二元组。
// 按层推进深度 depth，遇到值为 x 或 y 的节点时分别记录其深度与父节点，遍历完成后判断 d1 == d2 && p1 != p2 即可。
// 【图示推演】
// 示例：root = [1, 2, 3, null, 4, null, 5], x = 5, y = 4
//   depth=0: 出队 (1, null) -> 入队 (2, 1), (3, 1)
//   depth=1: 出队 (2, 1), (3, 1) -> 入队 (4, 2), (5, 3)
//   depth=2: 遇到 4 记录 (d2=2, p2=2)，遇到 5 记录 (d1=2, p1=3)
//   判断：d1 == d2 (2 == 2) 且 p1 != p2 (3 != 2) -> 返回 true
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点入队出队各一次。空间复杂度：O(n)。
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
    let [d1, d2] = [0, 0];
    let [p1, p2] = [null, null];
    // 按层维护队列，元素为 [节点, 父节点]
    const q: [TreeNode, TreeNode][] = [[root, null]];
    for (let depth = 0; q.length > 0; ++depth) {
        const t: [TreeNode, TreeNode][] = [];
        for (const [node, parent] of q) {
            // 找到 x 或 y 时记录深度与父节点
            if (node.val === x) {
                [d1, p1] = [depth, parent];
            } else if (node.val === y) {
                [d2, p2] = [depth, parent];
            }
            if (node.left) {
                t.push([node.left, node]);
            }
            if (node.right) {
                t.push([node.right, node]);
            }
        }
        q.splice(0, q.length, ...t);
    }
    // 判断两节点深度相等且父节点不同
    return d1 === d2 && p1 !== p2;
}
