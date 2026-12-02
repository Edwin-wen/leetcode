// ============================================================================
// 1666. 改变二叉树的根节点 - 方法一：自底向上模拟
//
// 【算法思路】
// 从叶节点 leaf 沿 parent 指针一路向上翻转到原根节点 root。
// 对路径上每个节点 cur（cur != root）：先保存祖父节点 gp = p.parent；
// 若 cur 原本有左孩子则将其改挂到 cur.right；将原父节点 p 设为 cur.left 且 p.parent = cur；
// 同时断开 p 原来指向 cur 的子节点指针，然后向上推进 cur = p, p = gp；最后将新根 leaf.parent 置空。
//
// 【图示推演】
// 示例：路径 7 -> 2 -> 5 -> 3（leaf=7, root=3）
//   cur=7, p=2: 7.left=2, 2.parent=7, 断开 2.left
//   cur=2, p=5: 2 原无左子，2.left=5, 5.parent=2, 断开 5.right
//   cur=5, p=3: 5 原左子 6 移至 5.right，5.left=3, 3.parent=5, 断开 3.left
//   最终置 7.parent = null，返回新根 7
//
// 【复杂度分析】
// 时间复杂度：O(h)，其中 h 为叶节点到根的路径长度，最坏情况 O(n)。
// 空间复杂度：O(1)，仅原地修改指针。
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
var flipBinaryTree = function (root, leaf) {
    let cur = leaf;
    let p = cur.parent;
    while (cur != root) {
        // 先保存祖父节点 gp 以便继续向上推进
        const gp = p.parent;
        if (cur.left != null) {
            // cur 若有左子节点，将其转移到右子节点位置
            cur.right = cur.left;
        }
        // 将原父节点 p 设为 cur 的左子节点并更新 parent
        cur.left = p;
        p.parent = cur;
        if (p.left == cur) {
            // 断开 p 原本指向 cur 的边
            p.left = null;
        } else if (p.right == cur) {
            p.right = null;
        }
        cur = p;
        p = gp;
    }
    leaf.parent = null;
    return leaf;
};
