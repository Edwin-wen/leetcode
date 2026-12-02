// ============================================================================
// 2583. 二叉树中的第 K 大层和 - 方法二：DFS + 排序
//
// 【算法思路】
// 使用深度优先搜索遍历二叉树，递归时携带当前节点深度 d（根节点深度为 0）。
// 若层和数组 arr 长度不超过 d，说明首次到达第 d 层，先追加 0；随后将当前节点值累加到 arr[d]。
// DFS 结束后，若 arr.size() < k 返回 -1，否则对 arr 排序并返回第 k 大的层和。
//
// 【图示推演】
// 以 root = [1, 2, null, 3], k = 1 为例：
//   dfs(1, 0) -> arr = [1]
//   dfs(2, 1) -> arr = [1, 2]
//   dfs(3, 2) -> arr = [1, 2, 3]
//   降序排列 [3, 2, 1] -> 第 1 大层和为 3。
//
// 【复杂度分析】
// 时间复杂度：O(n + h log h)，DFS 遍历 O(n)，排序层和数组 O(h log h)。
// 空间复杂度：O(h)，递归调用栈与层和数组均为 O(h)（最坏 O(n)）。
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
    const dfs = (root: TreeNode, d: number) => {
        if (!root) {
            return;
        }
        // 首次访问第 d 层时初始化该层和为 0
        if (arr.length <= d) {
            arr.push(0);
        }
        // 将当前节点值累加到对应深度 d
        arr[d] += root.val;
        dfs(root.left, d + 1);
        dfs(root.right, d + 1);
    };
    const arr: number[] = [];
    dfs(root, 0);
    if (arr.length < k) {
        return -1;
    }
    // 降序排序后返回第 k 大层和
    arr.sort((a, b) => b - a);
    return arr[k - 1];
}
