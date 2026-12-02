// ============================================================================
// 112. 路径总和 - 方法一：深度优先搜索（DFS）
//
// 【算法思路】
// 从根节点向下递归遍历，在路径延伸的过程中同步维护路径累计和（或剩余目标和）：
// 1. 若当前节点为空，无法构成有效路径，返回 false；
// 2. 更新当前路径和 s += root.val（或从目标值中减去 root.val）；
// 3. 当且仅当到达叶子节点（左右孩子均为空）且路径和等于 targetSum（或剩余为 0）时返回 true；
// 4. 否则递归检查左子树或右子树是否存在满足条件的路径，任意一侧成立即可。
//
// 【图示推演】
// 以 root = [5, 4, 8, 11, null, 13, 4, 7, 2], targetSum = 22 为例：
//   5 (s=5) -> 4 (s=9) -> 11 (s=20) -> 7 (叶子, s=27 != 22, false)
//                                   -> 2 (叶子, s=22 == 22, true!)
// 左分支短路命中 true，直接逐层返回 true。
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点最多被访问一次；空间复杂度：O(h)，h 为树高（递归栈空间，最坏 O(n)）。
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

function hasPathSum(root: TreeNode | null, targetSum: number): boolean {
    // 空节点返回 false
    if (root === null) {
        return false;
    }
    const { val, left, right } = root;
    // 叶子节点处判断剩余目标和是否恰好等于当前节点值
    if (left === null && right === null) {
        return targetSum - val === 0;
    }
    // 左右子树有一条路径成功即可
    return hasPathSum(left, targetSum - val) || hasPathSum(right, targetSum - val);
}
