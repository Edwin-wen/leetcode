// ============================================================================
// 559. N 叉树的最大深度 - 方法一：递归 (DFS)
//
// 【算法思路】
// N 叉树的最大深度定义为根节点到最远叶子节点路径上的节点总数，等价于所有子树最大深度加 1。
// 递归终止条件：若当前节点 root 为空，深度为 0。
// 否则遍历 root 的所有子节点列表 children，递归求取每个子树的最大深度并记录最大值 mx，最终返回 mx + 1（若无子节点则 mx = 0，叶子深度恰好为 1）。
//
// 【图示推演】
// 示例：root = [1, null, 3, 2, 4, null, 5, 6]（1 的孩子为 3,2,4；3 的孩子为 5,6）
// 叶子 5, 6, 2, 4：均返回深度 1
// 节点 3：mx = max(depth(5), depth(6)) = 1 -> 返回 1 + 1 = 2
// 节点 1：mx = max(depth(3)=2, depth(2)=1, depth(4)=1) = 2 -> 返回 1 + 2 = 3
//
// 【复杂度分析】
// - 时间复杂度：O(n)，每个节点仅被遍历访问一次，n 为 N 叉树节点总数。
// - 空间复杂度：O(n)，递归调用栈深度在最坏单链情况下为 O(n)。
// ============================================================================

/**
 * Definition for _Node.
 * class _Node {
 *     val: number
 *     children: _Node[]
 *
 *     constructor(val?: number, children?: _Node[]) {
 *         this.val = (val===undefined ? 0 : val)
 *         this.children = (children===undefined ? [] : children)
 *     }
 * }
 */

// 递归计算以 root 为根的 N 叉树最大深度
function maxDepth(root: _Node | null): number {
    // 空节点深度为 0
    if (!root) {
        return 0;
    }
    // 传入保底值 0 给 Math.max，确保叶子节点 children 为空时正确返回 1
    return 1 + Math.max(...root.children.map(child => maxDepth(child)), 0);
}
