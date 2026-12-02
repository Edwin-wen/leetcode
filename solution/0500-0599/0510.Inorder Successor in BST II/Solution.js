// ============================================================================
// 510. 二叉搜索树中的中序后继 II - 方法一：分情况讨论（不访问节点值）
//
// 【算法思路】
// 中序遍历中某个节点 node 的后继仅依赖树结构（无需比较节点 val）：
// 1）若 node 存在右子树，后继必为右子树中最左侧的节点；2）否则沿 parent 指针不断向上回溯，直到当前节点是其父节点的左孩子为止，此时父节点即为后继（若升至根仍无则为 null）。
//
// 【图示推演】
// 情况 1（有右子树）：node -> right -> 一路向左走到底 -> 即为后继
// 情况 2（无右子树）：node 一直作为 parent.right 向上走：
//     anc（第一个把当前子树挂在左边的祖先）
//     ╱
//    ... ╲ ... ╲ node -> 一路上爬直至 node == parent.left，返回 anc
//
// 【复杂度分析】
// 时间复杂度 O(h)，空间复杂度 O(1)，其中 h 为二叉搜索树的高度。
// ============================================================================

/**
 * // Definition for a Node.
 * function Node(val) {
 *    this.val = val;
 *    this.left = null;
 *    this.right = null;
 *    this.parent = null;
 * };
 */

/**
 * @param {Node} node
 * @return {Node}
 */
var inorderSuccessor = function (node) {
    // 有右子树时先入右子节点，再一直向左到底
    if (node.right) {
        node = node.right;
        // 沿 left 指针下探至最左端
        while (node.left) {
            node = node.left;
        }
        return node;
    }
    // 无右子树时顺着 parent 上溯直至脱离右分支
    while (node.parent && node === node.parent.right) {
        node = node.parent;
    }
    return node.parent;
};
