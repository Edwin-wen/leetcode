// ============================================================================
// 538. 把二叉搜索树转换为累加树 - 方法一：递归反中序遍历
//
// 【算法思路】
// 二叉搜索树 (BST) 的中序遍历（左-根-右）呈严格递增顺序，而反向中序遍历（右-根-左）则呈严格递减顺序。
// 每个节点的新值等于「原树中所有大于或等于该节点值的节点之和」，恰好就是在反中序遍历中截止到当前节点（含自身）的累加前缀和 s。
// 因此按「右子树 -> 当前节点 -> 左子树」递归遍历，到达当前节点时执行 s += root.val 并将 root.val 更新为 s 即可。
//
// 【图示推演】
// 示例：root = [1, 0, 2]，反中序访问次序：2 -> 1 -> 0
// 访问 2: s = 0 + 2 = 2 -> 节点 2 改为 2
// 访问 1: s = 2 + 1 = 3 -> 节点 1 改为 3
// 访问 0: s = 3 + 0 = 3 -> 节点 0 改为 3 -> 最终树 [3, 3, 2]
//
// 【复杂度分析】
// - 时间复杂度：O(n)，每个节点仅被访问和修改一次，n 为节点总数。
// - 空间复杂度：O(n)，递归栈深度在最坏链状树情况下为 O(n)。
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
 * @return {TreeNode}
 */
var convertBST = function (root) {
    let s = 0;
    function dfs(root) {
        if (!root) {
            return;
        }
        // 先递归处理右子树中所有更大的节点
        dfs(root.right);
        // 累加当前节点原值到 s 并写回节点
        s += root.val;
        root.val = s;
        // 再递归处理左子树
        dfs(root.left);
    }
    dfs(root);
    return root;
};
