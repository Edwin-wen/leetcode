// ============================================================================
// 98. 验证二叉搜索树：中序遍历递归
//
// 【算法思路】
// 有效二叉搜索树的中序遍历结果必然是严格单调递增序列，这比单独校验「左孩子 < 根 < 右孩子」更加充分且等价于全局子树值域约束。
// 在递归中序遍历过程中维护全局/闭包变量 prev 记录上一个访问到的节点（或节点值）：先递归检验左子树，若左子树非法直接返回 false；再判断当前节点值是否严格大于 prev，若满足 prev >= cur 则违反严格递增性质返回 false；最后更新 prev 并递归右子树。
//
// 【图示推演】
// 示例：root = [5, 1, 4, null, null, 3, 6]
// 中序遍历顺序：1 -> 5 -> 3 -> 4 -> 6
// 1) 访问 1: prev=null -> 更新 prev=1
// 2) 访问 5: 1 < 5 合法 -> 更新 prev=5
// 3) 访问 3: prev(5) >= 3，破坏严格递增性质！立即返回 false
//
// 【复杂度分析】
// 时间复杂度：O(n)，最坏遍历全部 n 个节点；空间复杂度：O(n)，取决于递归调用栈深度。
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
 * @return {boolean}
 */
var isValidBST = function (root) {
    let prev = null;
    const dfs = root => {
        if (!root) {
            return true;
        }
        // 递归校验左子树是否满足 BST
        if (!dfs(root.left)) {
            return false;
        }
        // 若当前节点值不大于中序前驱值，则返回 false
        if (prev && prev.val >= root.val) {
            return false;
        }
        // 更新中序前驱并继续递归右子树
        prev = root;
        return dfs(root.right);
    };
    return dfs(root);
};
