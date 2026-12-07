// ============================================================================
// 510. 二叉搜索树中的中序后继 II - 方法一：分情况讨论（不访问节点值）
//
// 【题目描述】
// 给定一棵二叉搜索树和其中的一个节点 node ，找到该节点在树中的中序后继。如果节点没有中序后继，请返回 null 。
//
// 一个节点 node 的中序后继是键值比 node.val 大所有的节点中键值最小的那个。
//
// 你可以直接访问结点，但无法直接访问树。每个节点都会有其父节点的引用。节点 Node 定义如下：
//
// class Node {
// public int val;
// public Node left;
// public Node right;
// public Node parent;
// }
//
// 示例 1：
//
// [图示见题面]
//
// 输入：tree = [2,1,3], node = 1
// 输出：2
// 解析：1 的中序后继结点是 2 。注意节点和返回值都是 Node 类型的。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：tree = [5,3,6,2,4,null,null,1], node = 6
// 输出：null
// 解析：该结点没有中序后继，因此返回 null 。
//
// 提示：
//
// - 树中节点的数目在范围 [1, 10^4] 内。
//
// - -10^5 <= Node.val <= 10^5
//
// - 树中各结点的值均保证唯一。
//
// 进阶：你能否在不访问任何结点的值的情况下解决问题?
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
 * Definition for a binary tree node.
 * class Node {
 *     val: number
 *     left: Node | null
 *     right: Node | null
 *     parent: Node | null
 *     constructor(val?: number, left?: Node | null, right?: Node | null, parent?: Node | null) {
 *         this.val = (val===undefined ? 0 : val)
 *         this.left = (left===undefined ? null : left)
 *         this.right = (right===undefined ? null : right)
 *         this.parent = (parent===undefined ? null : parent)
 *     }
 * }
 */

function inorderSuccessor(node: Node | null): Node | null {
    // 右子树非空时，右子树的最小节点（最左端）即为后继
    if (node.right) {
        node = node.right;
        // 持续向左下方移动
        while (node.left) {
            node = node.left;
        }
        return node;
    }
    // 右子树为空时沿 parent 向上回溯，直到成为父节点的左子树
    while (node.parent && node === node.parent.right) {
        node = node.parent;
    }
    return node.parent;
}
