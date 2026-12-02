// ============================================================================
// 998. 最大二叉树 II - 方法二：迭代
// 【算法思路】
// 若 val 大于根节点值，直接构造新根并将原 root 接为其左子树；否则沿着右链不断向下移动指针 curr，直到 curr.right 为空或 curr.right.val < val。
// 此时将原 curr.right 挂到新节点 node 的左子树位置（因为它在数组中位于 val 左侧），再令 curr.right = node 即可完成插入。
// 【图示推演】
// 示例：root = [5, 2, 3, null, 1], val = 4
//   root=5 > 4，curr=5，其右孩子 3 < 4，停止循环
//   令 node(4).left = 3，再令 5.right = node(4)
//   最终右链变为 5 -> 4(left: 3)
// 【复杂度分析】
// 时间复杂度：O(h)，h 为右链长度（最坏 O(n)）。空间复杂度：O(1)。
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

function insertIntoMaxTree(root: TreeNode | null, val: number): TreeNode | null {
    // val 大于根值时直接作为新根返回
    if (root.val < val) {
        return new TreeNode(val, root);
    }
    const node = new TreeNode(val);
    let curr = root;
    // 沿右链向下遍历直到右孩子为空或小于 val
    while (curr.right && curr.right.val > val) {
        curr = curr.right;
    }
    // 把原右子树接到新节点左子树，再将新节点接到 curr 右侧
    node.left = curr.right;
    curr.right = node;
    return root;
}
