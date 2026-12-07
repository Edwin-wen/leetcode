// ============================================================================
// 298. 二叉树最长连续序列 - 方法一：自底向上后序 DFS
//
// 【题目描述】
// 给你一棵指定的二叉树的根节点 root ，请你计算其中 最长连续序列路径 的长度。
//
// 最长连续序列路径 是依次递增 1 的路径。该路径，可以是从某个初始节点到树中任意节点，通过「父 - 子」关系连接而产生的任意路径。且必须从父节点到子节点，反过来是不可以的。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [1,null,3,2,4,null,null,null,5]
// 输出：3
// 解释：当中，最长连续序列是 3-4-5 ，所以返回结果为 3 。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：root = [2,null,3,2,null,1]
// 输出：2
// 解释：当中，最长连续序列是 2-3 。注意，不是 3-2-1，所以返回 2 。
//
// 提示：
//
// - 树中节点的数目在范围 [1, 3 * 10^4] 内
//
// - -3 * 10^4 <= Node.val <= 3 * 10^4
//
// 【算法思路】
// 题目要求的连续序列必须沿着「父 -> 子」方向逐层递增 1。
// 定义递归函数 dfs(root) 返回「以节点 root 为起点向下延伸的最长连续序列长度」。
// 先递归获取左、右子树各自的起始长度，默认接上当前节点加 1 得 l 和 r；随后检查：若左孩子非空但 left.val - root.val != 1，说明无法从左孩子延续，将 l 重置为 1；同理对右孩子检查并重置 r。
// 取 t = max(l, r) 更新全局最大值 ans，并将 t 返回给父节点。
//
// 【图示推演】
// 示例：root = [1, null, 3, 2, 4, null, null, null, 5]
//      1
//       ╲
//        3
//       ╱ ╲
//      2   4
//           ╲
//            5
// dfs(5) = 1 -> dfs(4): 5-4==1 -> r=2, ans=2
// dfs(2) = 1 -> dfs(3): 2-3!=1(l=1), 4-3==1(r=3) -> t=3, ans=3
// dfs(1): 3-1!=1 -> r=1 -> 最终 ans = 3
//
// 【复杂度分析】
// - 时间复杂度：O(n)，每个节点仅在 DFS 中访问一次，n 为二叉树节点数。
// - 空间复杂度：O(n)，递归栈空间取决于树高，最坏链状树为 O(n)。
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

function longestConsecutive(root: TreeNode | null): number {
    let ans = 0;
    const dfs = (root: TreeNode | null): number => {
        if (root === null) {
            return 0;
        }
        // 后序遍历得到左右分支向下延续的长度
        let l = dfs(root.left) + 1;
        let r = dfs(root.right) + 1;
        // 若孩子节点与当前节点差值不为 1，则重置对应分支长度为 1
        if (root.left && root.left.val - root.val !== 1) {
            l = 1;
        }
        if (root.right && root.right.val - root.val !== 1) {
            r = 1;
        }
        // 取两者最大值更新全局 ans 并返回给上层
        const t = Math.max(l, r);
        ans = Math.max(ans, t);
        return t;
    };
    dfs(root);
    return ans;
}
