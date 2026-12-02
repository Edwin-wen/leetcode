// ============================================================================
// 1650. 二叉树的最近公共祖先 III - 方法二：双指针
//
// 【算法思路】
// 将 p 到根和 q 到根的两条父链视作两条相交链表，利用双指针寻找交点。
// 指针 a、b 分别从 p、q 出发沿 parent 向上移动；若到达根节点（parent 为空）则跳转到对方起点。
// 两指针走过的总步数相同，必定在最近公共祖先节点相遇，空间复杂度降至 O(1)。
//
// 【图示推演】
// 示例：p=4（4->2->5->3），q=1（1->3），LCA 为 3
//   步 1：a=4->2, b=1->3
//   步 2：a=2->5, b=3->4（b 到根后跳至 p）
//   步 3：a=5->3, b=4->2
//   步 4：a=3->1（a 到根后跳至 q）, b=2->5
//   步 5：a=1->3, b=5->3 -> 相遇于节点 3，返回 3
//
// 【复杂度分析】
// 时间复杂度：O(h)，其中 h 为树的高度，最坏情况为 O(n)。
// 空间复杂度：O(1)，仅使用两个指针变量。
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

function lowestCommonAncestor(p: Node | null, q: Node | null): Node | null {
    // 双指针 a、b 分别初始化为 p 和 q
    let [a, b] = [p, q];
    while (a != b) {
        // a 到达根节点后转向 q
        a = a.parent ?? q;
        // b 到达根节点后转向 p，相遇点即为 LCA
        b = b.parent ?? p;
    }
    return a;
}
