// ============================================================================
// 2415. 反转二叉树的奇数层 - 方法一：BFS 层序遍历
// 【算法思路】
// 使用队列 q 对完美二叉树进行层序遍历，用变量 i 记录当前层号（根节点为第 0 层）。
// 当层号 i 为奇数时，使用双指针从两端向中间两两交换该层所有节点的 val 值（无需改动树结构指针）；同时将当前层节点的左右子节点按顺序入队，进入下一层。
// 【图示推演】
// 以 root = [2, 3, 5, 8, 13, 21, 34] 为例：
//   第 0 层 (偶): [2] -> 不反转，子层 [3, 5] 入队
//   第 1 层 (奇): [3, 5] -> 双指针交换节点值变为 [5, 3]，子层 [8, 13, 21, 34] 入队
//   第 2 层 (偶): [8, 13, 21, 34] -> 不反转，结束
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为二叉树节点总数，每个节点入队出队各一次。
// 空间复杂度：O(n)，队列最多存储最底层 (n+1)/2 个节点。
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

function reverseOddLevels(root: TreeNode | null): TreeNode | null {
    const q: TreeNode[] = [root];
    for (let i = 0; q.length > 0; ++i) {
        // 奇数层时双指针原地交换对称节点的 val
        if (i % 2) {
            for (let l = 0, r = q.length - 1; l < r; ++l, --r) {
                [q[l].val, q[r].val] = [q[r].val, q[l].val];
            }
        }
        const nq: TreeNode[] = [];
        // 收集下一层的所有左右子节点
        for (const { left, right } of q) {
            if (left) {
                nq.push(left);
                nq.push(right);
            }
        }
        // 用下一层节点数组替换当前层队列
        q.splice(0, q.length, ...nq);
    }
    return root;
}
