// ============================================================================
// 1315. 祖父节点值为偶数的节点和 - 方法一：DFS
// 【算法思路】
// 自顶向下深度优先搜索，定义 dfs(root, x) 返回以 root 为根且其父节点值为 x 的子树中，所有祖父节点值为偶数的节点值之和。
// 若 x 为偶数，则 root 的左右孩子恰好满足「祖父节点值为偶数」，将其值累加到答案中；同时把 root.val 作为父节点值继续递归左右子树，根节点初始传入奇数 1 占位。
// 【图示推演】
// 示例局部树：6(偶) -> 7(奇) -> 2, 7
// dfs(6, x=1): x 为奇，不加 6 的孩子；递归 dfs(7, 6) 和 dfs(8, 6)
// dfs(7, x=6): x=6 为偶 -> 累加 7 的孩子 2 和 7 (ans += 9)
//              继续传递父值 7 给子树 dfs(2, 7) 与 dfs(7, 7)
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点恰好被访问一次。
// 空间复杂度：O(n)，最坏情况下树退化为链，递归栈深度为 n。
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

function sumEvenGrandparent(root: TreeNode | null): number {
    const dfs = (root: TreeNode | null, x: number): number => {
        if (!root) {
            return 0;
        }
        const { val, left, right } = root;
        // 递归左右子树并向下传递当前节点值作为父值
        let ans = dfs(left, val) + dfs(right, val);
        // 若父值 x 为偶数，将左右孩子的值累加到答案
        if (x % 2 === 0) {
            ans += left?.val ?? 0;
            ans += right?.val ?? 0;
        }
        return ans;
    };
    // 根节点无父节点，传入奇数 1 启动 DFS
    return dfs(root, 1);
}
