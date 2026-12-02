// ============================================================================
// 1145. 二叉树着色游戏 - 方法一：DFS
// 【算法思路】
// 一号玩家占据节点 x 后，整棵树被节点 x 分割为三个互不连通的区域：x 的左子树（大小 l）、x 的右子树（大小 r）以及 x 的父节点方向剩余部分（大小 n - l - r - 1）。
// 二号玩家最优策略是紧邻 x 选择这三个区域中节点数最大的一个区域的入口节点，从而独占整个区域；只要 max(l, r, n - l - r - 1) > n / 2，二号玩家必胜。
// 【图示推演】
// 示例：n = 11, x = 3（完全二叉树 1..11）
// 节点 3 的左子树 l = 1 (节点 6)，右子树 r = 1 (节点 7)
// 父方向连通块大小 = 11 - 1 - 1 - 1 = 8
// max(1, 1, 8) = 8 > 11/2 (5) -> 二号玩家选父节点 1 即可独占 8 个节点，返回 true
// 【复杂度分析】
// 时间复杂度：O(n)，DFS 查找 x 与统计子树节点数各遍历至多 n 个节点。
// 空间复杂度：O(n)，最坏情况下递归调用栈深度为 n。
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
 * @param {number} n
 * @param {number} x
 * @return {boolean}
 */
var btreeGameWinningMove = function (root, n, x) {
    // DFS 定位值为 x 的目标节点
    const dfs = root => {
        if (!root || root.val === x) {
            return root;
        }
        return dfs(root.left) || dfs(root.right);
    };

    // 递归统计子树节点数量
    const count = root => {
        if (!root) {
            return 0;
        }
        return 1 + count(root.left) + count(root.right);
    };

    const node = dfs(root);
    const l = count(node.left);
    const r = count(node.right);
    // 三块连通区域中最大一块大于 n/2 则二号玩家必胜
    return Math.max(l, r, n - l - r - 1) > n / 2;
};
