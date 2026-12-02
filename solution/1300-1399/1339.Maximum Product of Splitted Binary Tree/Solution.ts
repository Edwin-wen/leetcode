// ============================================================================
// 1339. 分裂二叉树的最大乘积 - 方法一：两次 DFS
// 【算法思路】
// 删除树中任意一条边会将二叉树分成两棵子树，若整棵树的节点总和为 s，其中一棵子树和为 t，则另一棵必为 s - t，乘积为 t * (s - t)。
// 第一次 DFS 求出整棵树节点总和 s；第二次 DFS 后序计算每个节点的子树和 t，当 t < s 时用 t * (s - t) 更新全局最大乘积，最后对 10^9 + 7 取模。
// 【图示推演】
// 示例: root = [1, 2, 3, 4, 5, 6]
// 第一次 DFS: 整树总和 s = 1+2+3+4+5+6 = 21
// 第二次 DFS 枚举各子树和 t:
//   子树(4): t=4  -> 4*17=68;   子树(5): t=5  -> 5*16=80
//   子树(2): t=11 -> 11*10=110; 子树(6): t=6  -> 6*15=90
//   子树(3): t=9  -> 9*12=108 -> 最大乘积 ans = 110
// 【复杂度分析】
// 时间复杂度：O(n)，两次 DFS 各遍历每个节点一次。
// 空间复杂度：O(n)，递归栈深度最坏为树的高度 O(n)。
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

function maxProduct(root: TreeNode | null): number {
    const sum = (root: TreeNode | null): number => {
        if (!root) {
            return 0;
        }
        // 第一次 DFS 求出整棵树的节点总和 s
        return root.val + sum(root.left) + sum(root.right);
    };
    const s = sum(root);
    let ans = 0n;
    const mod = 1000000007n;
    const dfs = (root: TreeNode | null): number => {
        if (!root) {
            return 0;
        }
        // 第二次 DFS 计算当前子树和 t
        const t = root.val + dfs(root.left) + dfs(root.right);
        if (t < s) {
            // 使用 BigInt 计算乘积防止大数精度丢失
            const prod = BigInt(t) * BigInt(s - t);
            if (prod > ans) {
                ans = prod;
            }
        }
        return t;
    };
    dfs(root);
    return Number(ans % mod);
}
