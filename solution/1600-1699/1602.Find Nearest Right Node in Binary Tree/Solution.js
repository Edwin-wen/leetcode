// ============================================================================
// 1602. 找到二叉树中最近的右侧节点 - 方法一：BFS
//
// 【算法思路】
// 使用广度优先搜索（层序遍历）逐层从左到右访问二叉树节点，队列中同一层的节点天然保持从左到右的相邻顺序。
// 在每一层开始时记录当前层的节点个数 i，依次弹出本层节点；当弹出的节点等于目标节点 u 时，若本层还有剩余节点（i > 1），则此时队首元素即为 u 的最近右侧节点。
// 若 u 已是本层最后一个节点（i == 1），则其右侧没有同层节点，直接返回空指针。
//
// 【图示推演】
// 以 root = [1, 2, 3, null, 4, 5, 6], u = 4 为例：
//   第 1 层: 队列 [1] -> 弹出 1，入队 2, 3
//   第 2 层: 队列 [2, 3] -> 弹出 2 入队 4；弹出 3 入队 5, 6
//   第 3 层: 队列 [4, 5, 6]，本层剩余计数 i = 3
//     弹出 4 == u，此时 i = 3 > 1，队首为 5 -> 返回节点 5。
//
// 【复杂度分析】
// 时间复杂度：O(n)，最坏情况下每个节点入队和出队各一次。
// 空间复杂度：O(n)，队列中最多同时存储二叉树最宽一层的节点。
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
 * @param {TreeNode} u
 * @return {TreeNode}
 */
var findNearestRightNode = function (root, u) {
    const q = [root];
    while (q.length) {
        // 按层遍历，i 表示本层剩余节点数
        for (let i = q.length; i; --i) {
            root = q.shift();
            // 找到 u 后，若本层未结束则返回队首节点
            if (root == u) {
                return i > 1 ? q[0] : null;
            }
            // 将左右子节点入队
            if (root.left) {
                q.push(root.left);
            }
            if (root.right) {
                q.push(root.right);
            }
        }
    }
    return null;
};
