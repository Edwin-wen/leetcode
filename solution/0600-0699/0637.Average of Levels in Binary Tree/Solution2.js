// ============================================================================
// 637. 二叉树的层平均值 - 方法二：DFS
//
// 【算法思路】
// 在深度优先遍历时携带当前深度 i，用数组 s 和 cnt 分别累计每一层的节点值总和与节点个数。
// 首次到达深度 i（即 len(s) == i）时追加新层条目，否则在对应下标处累加；遍历完成后逐层计算 s[i] / cnt[i] 即为各层平均值。
//
// 【图示推演】
// root = [3, 9, 20, null, null, 15, 7]
//   dfs(3,  0): s=[3],       cnt=[1]
//   dfs(9,  1): s=[3, 9],    cnt=[1, 1]
//   dfs(20, 1): s=[3, 29],   cnt=[1, 2]
//   dfs(15, 2) & dfs(7, 2): s=[3, 29, 22], cnt=[1, 2, 2]
// 逐层相除 => [3.0, 14.5, 11.0]
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)（最坏递归深度与层数组），其中 n 为二叉树节点数。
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
 * @return {number[]}
 */
var averageOfLevels = function (root) {
    const s = [];
    const cnt = [];
    function dfs(root, i) {
        if (!root) {
            return;
        }
        // 首次遍历到深度 i 时初始化该层总和与计数
        if (s.length == i) {
            s.push(root.val);
            cnt.push(1);
        } else {
            // 已存在该层记录则累加数值和节点个数
            s[i] += root.val;
            cnt[i]++;
        }
        dfs(root.left, i + 1);
        dfs(root.right, i + 1);
    }
    dfs(root, 0);
    // 将每层总和除以对应节点数得到平均值列表
    return s.map((v, i) => v / cnt[i]);
};
