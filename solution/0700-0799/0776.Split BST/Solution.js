// ============================================================================
// 776. 拆分二叉搜索树 - 方法一：递归
//
// 【算法思路】
// 递归函数返回长度为 2 的节点数组 [small, large]，分别代表拆分后「所有节点 <= target」的 BST 根和「所有节点 > target」的 BST 根。
// 若当前节点 root 为空，直接返回 [null, null]。
// 若 root.val <= target，则 root 及其整个左子树都属于 small，只需递归拆分 root.right 得到 [l, r]，令 root.right = l 接回较小部分，返回 [root, r]；反之若 root.val > target，则 root 及其整个右子树都属于 large，递归拆分 root.left 得到 [l, r]，令 root.left = r，返回 [l, root]。
//
// 【图示推演】
// 示例：root = [4, 2, 6, 1, 3, 5, 7], target = 2
// 1. 根 4 > 2 -> 拆分左子树 2：
//    2 <= 2 -> 拆分右子树 3：
//      3 > 2 -> 拆分 3 的左子树 null 得 [null, null]，3.left=null -> 返回 [null, 3]
//    2.right = null -> 返回 [2(左1), 3]
// 2. 4.left = 3 -> 最终返回 [2(左1), 4(左3, 右6(5,7))]
//
// 【复杂度分析】
// - 时间复杂度：O(h)，其中 h 为 BST 的高度，最坏退化为链时为 O(n)。
// - 空间复杂度：O(h)，递归调用栈深度等于树高 h，最坏 O(n)。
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
 * @param {number} target
 * @return {TreeNode[]}
 */
var splitBST = function (root, target) {
    let ans = [null, null];
    // 空节点返回两棵空子树 [null, null]
    if (!root) {
        return ans;
    }
    // root.val <= target：仅需递归拆分右子树，将右子树中 <= target 的部分接回 root.right
    if (root.val <= target) {
        ans = splitBST(root.right, target);
        root.right = ans[0];
        ans[0] = root;
    } else {
        // root.val > target：仅需递归拆分左子树，将左子树中 > target 的部分接回 root.left
        ans = splitBST(root.left, target);
        root.left = ans[1];
        ans[1] = root;
    }
    return ans;
};
