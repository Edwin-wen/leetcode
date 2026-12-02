// ============================================================================
// 508. 出现次数最多的子树元素和 - 方法一：哈希表 + 后序 DFS
//
// 【算法思路】
// 每个节点的子树元素和等于左子树和 + 右子树和 + 当前节点值，天然适合自底向上的后序遍历。
// 在递归回溯算出每棵子树和 s 后，立即在哈希表 cnt 中累加坡频次并实时维护最大频次 mx；整棵树遍历完毕后，收集 cnt 中出现次数等于 mx 的全部元素和。
//
// 【图示推演】
// 以 root = [5, 2, -3] 为例：
// 叶节点 2 -> 子树和 2 (cnt[2]=1)
// 叶节点 -3 -> 子树和 -3 (cnt[-3]=1)
// 根节点 5 -> 子树和 5 + 2 + (-3) = 4 (cnt[4]=1) -> 最大频次 mx=1，返回 [2, -3, 4]
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)，其中 n 为二叉树节点数。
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

function findFrequentTreeSum(root: TreeNode | null): number[] {
    const cnt = new Map<number, number>();
    let mx = 0;
    const dfs = (root: TreeNode | null): number => {
        if (!root) {
            return 0;
        }
        const { val, left, right } = root;
        // 后序计算以当前节点为根的子树元素和
        const s = val + dfs(left) + dfs(right);
        // 更新哈希计数并同步维护最大频次 mx
        cnt.set(s, (cnt.get(s) ?? 0) + 1);
        mx = Math.max(mx, cnt.get(s)!);
        return s;
    };
    dfs(root);
    // 筛选出出现次数等于 mx 的全部子树和
    return Array.from(cnt.entries())
        .filter(([_, c]) => c === mx)
        .map(([s, _]) => s);
}
