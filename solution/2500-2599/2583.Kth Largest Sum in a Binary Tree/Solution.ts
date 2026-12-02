// ============================================================================
// 2583. 二叉树中的第 K 大层和 - 方法一：BFS + 排序
//
// 【算法思路】
// 使用广度优先搜索（层序遍历）按层遍历二叉树，每层累加该层所有节点值（使用 64 位整数防溢出）
// 并存入数组 arr。遍历结束后，若总层数小于 k 则返回 -1；
// 否则将 arr 降序排序（或取前 k 大），返回第 k 大的层和 arr[k - 1]。
//
// 【图示推演】
// 以 root = [5, 8, 9, 2, 1, 3, 7, 4, 6], k = 2 为例：
//   第 1 层：5
//   第 2 层：8 + 9 = 17
//   第 3 层：2 + 1 + 3 + 7 = 13
//   第 4 层：4 + 6 = 10
//   层和降序排列：[17, 13, 10, 5] -> 第 2 大为 13。
//
// 【复杂度分析】
// 时间复杂度：O(n + h log h)，其中 n 为节点数，h 为树高（最坏 O(n log n)）。
// 空间复杂度：O(n)，BFS 队列与层和数组最坏占用 O(n) 空间。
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

function kthLargestLevelSum(root: TreeNode | null, k: number): number {
    const arr: number[] = [];
    const q = [root];
    while (q.length) {
        let t = 0;
        // BFS 分层遍历并累加当前层节点总和
        for (let n = q.length; n > 0; --n) {
            root = q.shift();
            t += root.val;
            if (root.left) {
                q.push(root.left);
            }
            if (root.right) {
                q.push(root.right);
            }
        }
        arr.push(t);
    }
    // 层数少于 k 时返回 -1
    if (arr.length < k) {
        return -1;
    }
    // 降序排列层和并返回第 k 大
    arr.sort((a, b) => b - a);
    return arr[k - 1];
}
