// ============================================================================
// 116. 填充每个节点的下一个右侧节点指针 - 方法二（TS 实现）：自右向左的 BFS 层序串联
//
// 【题目描述】
// 给定一个 完美二叉树 ，其所有叶子节点都在同一层，每个父节点都有两个子节点。二叉树定义如下：
//
// struct Node {
// int val;
// Node *left;
// Node *right;
// Node *next;
// }
//
// 填充它的每个 next 指针，让这个指针指向其下一个右侧节点。如果找不到下一个右侧节点，则将 next 指针设置为 NULL。
//
// 初始状态下，所有 next 指针都被设置为 NULL。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [1,2,3,4,5,6,7]
// 输出：[1,#,2,3,#,4,5,6,7,#]
// 解释：给定二叉树如图 A 所示，你的函数应该填充它的每个 next 指针，以指向其下一个右侧节点，如图 B 所示。序列化的输出按层序遍历排列，同一层节点由 next 指针连接，'#' 标志着每一层的结束。
//
// 示例 2:
//
// 输入：root = []
// 输出：[]
//
// 提示：
//
// - 树中节点的数量在 [0, 2^12 - 1] 范围内
//
// - -1000 <= node.val <= 1000
//
// 进阶：
//
// - 你只能使用常量级额外空间。
//
// - 使用递归解题也符合要求，本题中递归程序占用的栈空间不算做额外的空间复杂度。
//
// 【算法思路】
// 本 TypeScript 实现采用从右到左的广度优先搜索（BFS）逆序串联每层节点：
// 1. 维护指针 pre 表示同一层中当前节点右侧的相邻节点（每层初始为 null）；
// 2. 每次先将右孩子、再将左孩子压入队列，从而保证下一层出队顺序严格从右到左；
// 3. 出队节点时直接令 node.next = pre，并更新 pre = node。
//
// 【图示推演】
// 以 [1, 2, 3, 4, 5, 6, 7] 为例：
//   第 1 层出队顺序：[1]           -> 1.next = null，入队 3, 2
//   第 2 层出队顺序：[3, 2]        -> 3.next = null, 2.next = 3，入队 7, 6, 5, 4
//   第 3 层出队顺序：[7, 6, 5, 4]  -> 7->null, 6->7, 5->6, 4->5
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点仅入队、出队一次；空间复杂度：O(n)，队列最多存储一层节点。
// ============================================================================

/**
 * Definition for Node.
 * class Node {
 *     val: number
 *     left: Node | null
 *     right: Node | null
 *     next: Node | null
 *     constructor(val?: number, left?: Node, right?: Node, next?: Node) {
 *         this.val = (val===undefined ? 0 : val)
 *         this.left = (left===undefined ? null : left)
 *         this.right = (right===undefined ? null : right)
 *         this.next = (next===undefined ? null : next)
 *     }
 * }
 */

function connect(root: Node | null): Node | null {
    if (root == null) {
        return root;
    }
    const queue = [root];
    while (queue.length !== 0) {
        const n = queue.length;
        // pre 记录当前层右侧已处理节点，每层最右节点的 next 为 null
        let pre = null;
        for (let i = 0; i < n; i++) {
            const node = queue.shift();
            // 由于从右向左遍历，直接将当前节点指向右侧前驱 pre
            node.next = pre;
            pre = node;
            const { left, right } = node;
            // 先压入 right 再压入 left，保证下一层从右到左出队
            left && queue.push(right, left);
        }
    }
    return root;
}
