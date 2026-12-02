// ============================================================================
// 2096. 从二叉树一个节点到另一个节点每一步的方向 - 方法四：显式栈对齐根路径
//
// 【算法思路】
// 1. 结合方法二与方法三的优点：省去单独求 LCA 的步骤，同时用显式栈替代递归 DFS，彻底避免退化链树导致的栈溢出。
// 2. 用三态显式栈（state 0 探左、state 1 改右、state 2 回溯）从 root 分别求出到 startValue 与 destValue 的方向串 pathToStart 和 pathToDest。
// 3. 跳过二者的最长公共前缀 i，返回 len(pathToStart) - i 个 'U' 拼接 pathToDest[i:]。
//
// 【图示推演】
// 显式栈从 root 分别求出:
//   pathToStart = 「...」 (root -> start)
//   pathToDest  = 「...」 (root -> dest)
// 跳过相同前缀 [0..i-1] (即 root -> LCA)
// 拼接: 'U' * (len(pathToStart) - i) + pathToDest[i:]
//
// 【复杂度分析】
// 时间复杂度：O(n)，两次显式栈遍历及一次线性前缀比较。
// 空间复杂度：O(n)，显式栈与路径数组最坏占用 O(n) 空间。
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
 * @param {number} startValue
 * @param {number} destValue
 * @return {string}
 */
var getDirections = function (root, startValue, destValue) {
    const dfs = (start, x, path) => {
        const stk = [[start, 0]];
        while (stk.length) {
            const [node, state] = stk.pop();
            if (state === 0) {
                if (node === null) {
                    continue;
                }
                if (node.val === x) {
                    return true;
                }
                // 显式栈状态 0 先向左走并压入状态 1
                path.push('L');
                stk.push([node, 1]);
                stk.push([node.left, 0]);
            } else if (state === 1) {
                // 状态 1 表示左子树失败，改为 'R' 探索右子树
                path[path.length - 1] = 'R';
                stk.push([node, 2]);
                stk.push([node.right, 0]);
            } else {
                path.pop();
            }
        }
        return false;
    };
    const pathToStart = [];
    const pathToDest = [];
    dfs(root, startValue, pathToStart);
    dfs(root, destValue, pathToDest);
    let i = 0;
    // 去除两条根路径的最长公共前缀后拼接结果
    while (i < pathToStart.length && i < pathToDest.length && pathToStart[i] === pathToDest[i]) {
        ++i;
    }
    return 'U'.repeat(pathToStart.length - i) + pathToDest.slice(i).join('');
};
