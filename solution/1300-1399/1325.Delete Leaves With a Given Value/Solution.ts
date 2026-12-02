// ============================================================================
// 1325. 删除给定值的叶子节点 - 方法一：后序递归
// 【算法思路】
// 删除值为 target 的叶子后，其父节点可能成为新的叶子并触发连锁删除，因此必须采用后序遍历（自底向上）。
// 先递归处理左右子树并更新 root.left 与 root.right；随后若当前节点左右子树均为空且值等于 target，则返回空指针将其删除，否则保留返回 root。
// 【图示推演】
// 示例：root = [1, 2, 3, 2, null, 2, 4], target = 2
// 后序先删底层叶子 2 -> 节点 2(左子) 变为叶子且 val==2 -> 继续删除
// 节点 3 左子 2 被删，右子 4 保留 -> 节点 3 保留
// 最终得到 [1, null, 3, null, 4]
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

function removeLeafNodes(root: TreeNode | null, target: number): TreeNode | null {
    if (!root) {
        return null;
    }
    // 先递归处理左右子树，确保连锁删除生效
    root.left = removeLeafNodes(root.left, target);
    root.right = removeLeafNodes(root.right, target);
    // 当前节点若成为值为 target 的叶子则返回 null
    if (!root.left && !root.right && root.val == target) {
        return null;
    }
    // 否则保留当前节点
    return root;
}
